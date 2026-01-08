package com.example.wzj01;


import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class IDCardOCRActivity extends AppCompatActivity {
    private static final int REQUEST_CAMERA = 101;
    private static final int REQUEST_CAMERA_PERMISSION = 200;
    private static final int REQUEST_IMAGE = 100;
    private ImageView imageView;
    private Bitmap bitmap;
    private static String HTTPRequestMethod = "POST";
    private static String CanonicalURI = "/";
    private static String CanonicalQueryString = "";
    private static String CanonicalHeaders = "content-type:application/json; charset=utf-8\nhost:ocr.tencentcloudapi.com\n";
    private static String SignedHeaders = "content-type;host";//参与签名的头部信息
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_idcard_ocractivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageView = findViewById(R.id.imageView);
        Button btnCamera = findViewById(R.id.btnCamera);
        Button btnSelect = findViewById(R.id.btnSelect);
        Button btnUpload = findViewById(R.id.btnUpload);

        btnCamera.setOnClickListener(v -> {
            if (checkSelfPermission(android.Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {

                // 申请相机权限
                requestPermissions(
                        new String[]{android.Manifest.permission.CAMERA},
                        REQUEST_CAMERA_PERMISSION
                );
            } else {
                openCamera();
            }
        });

        btnSelect.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK,
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, REQUEST_IMAGE);
        });

        btnUpload.setOnClickListener(v -> {
            if (bitmap != null) {
                new Thread(() -> {
                    String result = doOCR(bitmap);
                    runOnUiThread(() -> {
                        Intent intent = new Intent(IDCardOCRActivity.this, ResultActivity.class);
                        intent.putExtra("json", result);
                        startActivity(intent);
                    });
                }).start();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK || data == null) {
            return;
        }

        try {
            if (requestCode == REQUEST_IMAGE) {
                // 相册选择
                Uri uri = data.getData();
                bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
                imageView.setImageBitmap(bitmap);

            } else if (requestCode == REQUEST_CAMERA) {
                // 拍照
                Bundle extras = data.getExtras();
                bitmap = (Bitmap) extras.get("data"); // 系统返回缩略图
                imageView.setImageBitmap(bitmap);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private String doOCR(Bitmap bitmap) {
            try {
                // 1. Bitmap -> Base64
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                String base64 = Base64.encodeToString(baos.toByteArray(), Base64.NO_WRAP);

                // 2. 请求体
                JSONObject json = new JSONObject();
                json.put("ImageBase64", base64);
                json.put("CardSide", "FRONT");

                String payload = json.toString();

                // 3. 时间
                long timestamp = System.currentTimeMillis() / 1000;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
                String dateString = sdf.format(new Date(timestamp * 1000));

                String SecretId = "";
                String SecretKey = "";

                // 4. 拼接 canonical request
                String CanonicalRequest =
                        HTTPRequestMethod + '\n' +
                                CanonicalURI + '\n' +
                                CanonicalQueryString + '\n' +
                                CanonicalHeaders + '\n' +
                                SignedHeaders + '\n' +
                                TSActivity.sha256(payload);

                String credentialScope = dateString + "/" + "ocr" + "/" + "tc3_request";
                String hashedCanonicalRequest = TSActivity.sha256(CanonicalRequest);
                String stringToSign = "TC3-HMAC-SHA256" + "\n" +
                        timestamp + "\n" +
                        credentialScope + "\n" +
                        hashedCanonicalRequest;

                byte[] secretDate = TSActivity.hmacSHA256(("TC3" + SecretKey).getBytes("UTF-8"), dateString);
                byte[] secretService = TSActivity.hmacSHA256(secretDate, "ocr");
                byte[] secretSigning = TSActivity.hmacSHA256(secretService, "tc3_request");
                String signature = TSActivity.hmacSHA256Hex(secretSigning, stringToSign);

                String authorization = "TC3-HMAC-SHA256" + ' ' +
                        "Credential=" + SecretId + '/' + credentialScope + ", " +
                        "SignedHeaders=" + SignedHeaders + ", " +
                        "Signature=" + signature;

                // 5. HttpURLConnection
                URL url = new URL("https://ocr.tencentcloudapi.com/");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                conn.setRequestProperty("Host", "ocr.tencentcloudapi.com");
                conn.setRequestProperty("X-TC-Action", "IDCardOCR");
                conn.setRequestProperty("X-TC-Version", "2018-11-19");
                conn.setRequestProperty("X-TC-Timestamp", String.valueOf(timestamp));
                conn.setRequestProperty("X-TC-Region", "ap-guangzhou");
                conn.setRequestProperty("Authorization", authorization);

                OutputStream os = conn.getOutputStream();
                os.write(payload.getBytes("UTF-8"));
                os.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String line, result = "";
                while ((line = br.readLine()) != null) result += line;
                return result;

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

    private void openCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, REQUEST_CAMERA);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera(); // 用户同意后再打开相机
            }
        }
    }
}