package com.example.tic_tac_toe;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;

import com.google.android.material.snackbar.Snackbar;

import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.tic_tac_toe.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9, btnRestart;
    TextView txtResult;
    String b1, b2, b3, b4, b5, b6, b7, b8, b9;
    int flag=0;
    int Count=0;
    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);

//
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        init();


        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                newGame();
                txtResult.setText("");
            }
        });


    }

   private void init(){
        btn1 = findViewById(R.id.btn1);
       btn2 = findViewById(R.id.btn2);
       btn3 = findViewById(R.id.btn3);
       btn4 = findViewById(R.id.btn4);
       btn5 = findViewById(R.id.btn5);
       btn6 = findViewById(R.id.btn6);
       btn7 = findViewById(R.id.btn7);
       btn8 = findViewById(R.id.btn8);
       btn9 = findViewById(R.id.btn9);
       txtResult = findViewById(R.id.txtResult);
       btnRestart = findViewById(R.id.btnRestart);
   }

   public void check(View v) {

       Button currBtn = (Button) v;
       if (currBtn.getText().toString().equals("")) {
           Count++;

           if (flag == 0) {
               currBtn.setText("X");

               flag = 1;
           } else {
               currBtn.setText("O");
               flag = 0;
           }

           if (Count > 4) {
               b1 = btn1.getText().toString();
               b2 = btn2.getText().toString();
               b3 = btn3.getText().toString();
               b4 = btn4.getText().toString();
               b5 = btn5.getText().toString();
               b6 = btn6.getText().toString();
               b7 = btn7.getText().toString();
               b8 = btn8.getText().toString();
               b9 = btn9.getText().toString();

               //Condition
               if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")) {
                   Toast.makeText(this, "Winner is : " + b1, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b1+" WON the game \uD83C\uDF89");

               } else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) {
                   Toast.makeText(this, "Winner is : " + b4, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b4+" WON the game \uD83C\uDF89");

               } else if (b7.equals(b8) && b8.equals(b9) && !b7.equals("")) {
                   Toast.makeText(this, "Winner is : " + b7, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b7+" WON the game \uD83C\uDF89");


               } else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
                   Toast.makeText(this, "Winner is : " + b1, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b1+" WON the game \uD83C\uDF89");

               } else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
                   Toast.makeText(this, "Winner is : " + b2, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b2+" WON the game \uD83C\uDF89");


               } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
                   Toast.makeText(this, "Winner is : " + b3, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b3+" WON the game \uD83C\uDF89");


               } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
                   Toast.makeText(this, "Winner is : " + b1, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b1+" WON the game \uD83C\uDF89");


               } else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")) {
                   Toast.makeText(this, "Winner is : " + b3, Toast.LENGTH_SHORT).show();
                   txtResult.setText(b3+" WON the game \uD83C\uDF89");


               } else  if(Count==9){
                   Toast.makeText(this, "Game Draw : " , Toast.LENGTH_SHORT).show();
                   txtResult.setText("Game Draw \uD83D\uDE45\uD83C\uDFFC");
               }


           }


       }

   }

   public void newGame(){

       btn1.setText("");
       btn2.setText("");
       btn3.setText("");
       btn4.setText("");
       btn5.setText("");
       btn6.setText("");
       btn7.setText("");
       btn8.setText("");
       btn9.setText("");

       Count=0;
       flag=0;
   }

}