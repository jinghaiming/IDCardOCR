package com.example.wzj01;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class DBActivity extends AppCompatActivity {
    Myopenhelper myopenhelper;
    SQLiteDatabase database;
    Button button1,button2,button3,button4;
    EditText editText1,editText2,editText3;
    TextView textView4;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_db);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1=findViewById(R.id.dbbutton1);
        button2=findViewById(R.id.dbbutton2);
        button3=findViewById(R.id.dbbutton3);
        button4=findViewById(R.id.dbbutton4);

        editText1=findViewById(R.id.dbeditText1);
        editText2=findViewById(R.id.dbeditText2);
        editText3=findViewById(R.id.dbeditText3);

        textView4=findViewById(R.id.textView11);

        myopenhelper=new Myopenhelper(this,"wzj",null,1);
        database=myopenhelper.getWritableDatabase();

        //database.execSQL("drop table if exists person");

        database.execSQL("CREATE TABLE IF NOT EXISTS person (_id INTEGER PRIMARY KEY AUTOINCREMENT," + "name TEXT," + "age INTEGER)");

        //ContentValues values1=new ContentValues();
        //values1.put("name","wzj");
        //values1.put("age",20);
        //database.insert("person",null,values1);

        //ContentValues values2=new ContentValues();
        //values2.put("age",10);
        //database.update("person",values2,"name=?",
        //       new String[]{"wzj"});

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues values=new ContentValues();
                values.put("name",editText1.getText().toString());
                values.put("age",Integer.valueOf(editText2.getText().toString()));
                database.insert("person",null,values);

            }
        });

        button2.setOnClickListener(v -> {

            String str1 = editText1.getText().toString().trim();
            String str2 = editText2.getText().toString().trim();

            StringBuilder whereClause = new StringBuilder();
            List<String> whereArgsList = new ArrayList<>();

            if (!str1.isEmpty()) {
                whereClause.append("name=?");
                whereArgsList.add(str1);
            }

            if (!str2.isEmpty()) {
                if (whereClause.length() > 0) {
                    whereClause.append(" AND ");
                }
                whereClause.append("age=?");
                whereArgsList.add(str2);
            }

            String[] whereArgs = whereArgsList.toArray(new String[0]);

            database.delete(
                    "person",
                    whereClause.length() == 0 ? null : whereClause.toString(),
                    whereArgs
            );
        });


        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str1=editText1.getText().toString();
                if(str1.equals("Name")){str1="";}
                String str2=editText2.getText().toString();
                //database.delete("person","name=? AND age=?",new String[]{str1,str2});
                if(str2.equals("Age")){str2="";}

                StringBuilder whereClause=new StringBuilder();
                List<String> whereArgsList=new ArrayList<>();

                if(!str1.isEmpty()){
                    whereClause.append("name=?");
                    whereArgsList.add(str1);
                }
                if(!str2.isEmpty()){
                    whereClause.append("age=?");
                    whereArgsList.add(str2);
                }

                String[] whereArgs=whereArgsList.toArray(new String[0]);

                ContentValues values=new ContentValues();
                values.put("age",Integer.valueOf(editText3.getText().toString()));

                database.update("person",values,whereClause.toString(),whereArgs);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textView4.setText("");
                String str1=editText1.getText().toString();
                if(str1.equals("Name")){str1="";}
                String str2=editText2.getText().toString();
                //database.delete("person","name=? AND age=?",new String[]{str1,str2});
                if(str2.equals("Age")){str2="";}

                /*StringBuilder whereClause=new StringBuilder();
                List<String> whereArgsList=new ArrayList<>();

                if(!str1.isEmpty()){
                    whereClause.append("name=?");
                    whereArgsList.add(str1);
                }
                if(!str2.isEmpty()){
                    whereClause.append("age=?");
                    whereArgsList.add(str2);
                }*/

                StringBuilder whereClause = new StringBuilder();
                List<String> whereArgsList = new ArrayList<>();

                if (!str1.isEmpty()) {
                    whereClause.append("name=?");
                    whereArgsList.add(str1);
                }

                if (!str2.isEmpty()) {
                    if (whereClause.length() > 0) {
                        whereClause.append(" AND ");
                    }
                    whereClause.append("age=?");
                    whereArgsList.add(str2);
                }


                String[] whereArgs=whereArgsList.toArray(new String[0]);

                Cursor cursor=database.query("person",null,whereClause.toString(),whereArgs,null,null,null);

                if(cursor!=null && cursor.moveToFirst()){
                    cursor.moveToFirst();
                    do {
                        @SuppressLint("Range")
                        String name=cursor.getString(cursor.getColumnIndex("name"));
                        @SuppressLint("Range")
                        int age=cursor.getInt(cursor.getColumnIndex("age"));

                        //textView4.append(name+age+"\n");
                        textView4.append("姓名：" + name + "  年龄：" + age + "\n");
                    }while(cursor.moveToNext());
                }

                cursor.close();
            }
        });

    }
}