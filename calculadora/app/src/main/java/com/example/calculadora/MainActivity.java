package com.example.calculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fathzer.soft.javaluator.DoubleEvaluator;



public class MainActivity extends AppCompatActivity {
    private TextView tvRes; // mostrar el resultat
    private StringBuilder expressio = new StringBuilder(); // ex: "33+5+15")

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvRes = findViewById(R.id.tvRes);
        Button btn0 = findViewById(R.id.button0);
        Button btn1 = findViewById(R.id.button1);
        Button btn2 = findViewById(R.id.button2);
        Button btn3 = findViewById(R.id.button3);
        Button btn4 = findViewById(R.id.button4);
        Button btn5 = findViewById(R.id.button5);
        Button btn6 = findViewById(R.id.button6);
        Button btn7 = findViewById(R.id.button7);
        Button btn8 = findViewById(R.id.button8);
        Button btn9 = findViewById(R.id.button9);
        Button btnPlus = findViewById(R.id.buttonPlus);
        Button btnEquals = findViewById(R.id.buttonEqual);
        Button btnMenos = findViewById(R.id.buttonMenos);
        Button btnMulti = findViewById(R.id.buttonMulti);
        Button btnDiv = findViewById(R.id.buttonDiv);
        Button btnBorrar = findViewById(R.id.buttonBorrar);
        Button btnClear = findViewById(R.id.buttonClear);
        Button btnComa = findViewById(R.id.buttonComa);

        // Listeners
        btn0.setOnClickListener(v -> afegirNum("0"));
        btn1.setOnClickListener(v -> afegirNum("1"));
        btn2.setOnClickListener(v -> afegirNum("2"));
        btn3.setOnClickListener(v -> afegirNum("3"));
        btn4.setOnClickListener(v -> afegirNum("4"));
        btn5.setOnClickListener(v -> afegirNum("5"));
        btn6.setOnClickListener(v -> afegirNum("6"));
        btn7.setOnClickListener(v -> afegirNum("7"));
        btn8.setOnClickListener(v -> afegirNum("8"));
        btn9.setOnClickListener(v -> afegirNum("9"));
        btnPlus.setOnClickListener(v -> operacio('+'));
        btnMenos.setOnClickListener(v -> operacio('-'));
        btnMulti.setOnClickListener(v -> operacio('*'));
        btnDiv.setOnClickListener(v -> operacio('/'));
        btnEquals.setOnClickListener(v -> evaluar());
        btnClear.setOnClickListener(v -> clear());
        btnBorrar.setOnClickListener(v -> borrar());
        btnComa.setOnClickListener(v -> operacio('.'));


        actualitzar();
    }

    private void afegirNum(String c) {
        expressio.append(c);
        tvRes.setText(expressio.toString());
        actualitzar();
    }

    private void operacio(char o) {
        // Permetre '+' només si encara no n'hi ha (evita "33++-5")
        // codi ...
        if (expressio.length() != 0){
            if (expressio.charAt(expressio.length()-1) != 'o'){
                if (expressio.charAt(expressio.length()-1) == '+' || expressio.charAt(expressio.length()-1) == '-'
                        || expressio.charAt(expressio.length()-1) == '*' || expressio.charAt(expressio.length()-1) == '/'){
                    borrar();
                }
                expressio.append(o);
                tvRes.setText(expressio.toString());
                actualitzar();
            }
        }
    }

    private void evaluar() {
        // https://mvnrepository.com/artifact/com.fathzer/javaluator
        // https://github.com/fathzer/javaluator  3.0.6
        // "(2^3-1)*sin(pi/4)/ln(pi^2)" = 2.1619718020347976

        if (expressio.length() > 0 && expressio.charAt(expressio.length() -1 ) != '+'
            && expressio.charAt(expressio.length() -1 ) != '-' && expressio.charAt(expressio.length() -1 ) != '/'
            && expressio.charAt(expressio.length() -1 ) != '*' && expressio.charAt(expressio.length() -1 ) != '.'){
            // evaluem
            DoubleEvaluator evaluator = new DoubleEvaluator();
            var result = evaluator.evaluate(expressio.toString());

            // mostrem resultat
            // try/catch
            tvRes.setText(result.toString());
            expressio.setLength(0);
            expressio.append(result);
        }
    }

    private void clear(){

        expressio.setLength(0);
        actualitzar();
    }

    private void borrar(){
        expressio.setLength(expressio.length() -1 );
        actualitzar();
    }

    private void actualitzar() {
        tvRes.setText(expressio.toString());
    }
}