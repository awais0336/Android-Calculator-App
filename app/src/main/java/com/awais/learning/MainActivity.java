package com.awais.learning;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {

    TextView scrntxt;
    String currentInput = "";
    String operator = "";
    double firstNumber = 0;
    boolean isOperatorPressed = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        scrntxt = findViewById(R.id.scrntxt);


        Button button0 = findViewById(R.id.button31);
        Button button1 = findViewById(R.id.button14);
        Button button2 = findViewById(R.id.button15);
        Button button3 = findViewById(R.id.button28);
        Button button4 = findViewById(R.id.button10);
        Button button5 = findViewById(R.id.button11);
        Button button6 = findViewById(R.id.button12);
        Button button7 = findViewById(R.id.button6);
        Button button8 = findViewById(R.id.button7);
        Button button9 = findViewById(R.id.button8);


        Button buttonAdd = findViewById(R.id.button33);
        Button buttonSub = findViewById(R.id.button29);
        Button buttonMul = findViewById(R.id.button13);
        Button buttonDiv = findViewById(R.id.button9);
        Button buttonDot = findViewById(R.id.button30);
        Button buttonEqual = findViewById(R.id.button32);
        Button buttonClear = findViewById(R.id.button4);
        Button buttonDel = findViewById(R.id.button5);


        Button buttonSin = findViewById(R.id.button20);
        Button buttonCos = findViewById(R.id.button21);
        Button buttonTan = findViewById(R.id.button22);
        Button buttonSinh = findViewById(R.id.button23);
        Button buttonCosh = findViewById(R.id.button24);
        Button buttonTanh = findViewById(R.id.button25);
        Button buttonSquare = findViewById(R.id.button18);
        Button buttonLog = findViewById(R.id.button19);
        Button buttonPi = findViewById(R.id.button);
        Button buttonRand = findViewById(R.id.button26);


        button0.setOnClickListener(v -> append("0"));
        button1.setOnClickListener(v -> append("1"));
        button2.setOnClickListener(v -> append("2"));
        button3.setOnClickListener(v -> append("3"));
        button4.setOnClickListener(v -> append("4"));
        button5.setOnClickListener(v -> append("5"));
        button6.setOnClickListener(v -> append("6"));
        button7.setOnClickListener(v -> append("7"));
        button8.setOnClickListener(v -> append("8"));
        button9.setOnClickListener(v -> append("9"));
        buttonDot.setOnClickListener(v -> append("."));


        buttonAdd.setOnClickListener(v -> setOperator("+"));
        buttonSub.setOnClickListener(v -> setOperator("-"));
        buttonMul.setOnClickListener(v -> setOperator("*"));
        buttonDiv.setOnClickListener(v -> setOperator("/"));
        buttonEqual.setOnClickListener(v -> calculate());


        buttonClear.setOnClickListener(v -> {
            currentInput = "";
            operator = "";
            firstNumber = 0;
            isOperatorPressed = false;
            scrntxt.setText("0");
            Toast.makeText(this, "Everything cleared!", Toast.LENGTH_SHORT).show();
        });


        buttonDel.setOnClickListener(v -> {
            if (currentInput.length() > 0) {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                scrntxt.setText(currentInput);
            }
        });


        buttonSin.setOnClickListener(v -> applyFunction("sin"));
        buttonCos.setOnClickListener(v -> applyFunction("cos"));
        buttonTan.setOnClickListener(v -> applyFunction("tan"));
        buttonSinh.setOnClickListener(v -> applyFunction("sinh"));
        buttonCosh.setOnClickListener(v -> applyFunction("cosh"));
        buttonTanh.setOnClickListener(v -> applyFunction("tanh"));
        buttonLog.setOnClickListener(v -> applyFunction("log"));
        buttonSquare.setOnClickListener(v -> applyFunction("square"));
        buttonPi.setOnClickListener(v -> append(String.valueOf(Math.PI)));
        buttonRand.setOnClickListener(v -> append(String.valueOf(Math.random())));
    }

    private void append(String val) {
        currentInput += val;
        scrntxt.setText(currentInput);
    }

    private void setOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstNumber = Double.parseDouble(currentInput);
            operator = op;
            currentInput = "";
            scrntxt.setText(op);
        }
    }

    private void calculate() {
        if (operator.isEmpty() || currentInput.isEmpty()) return;

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;

        if (operator.equals("+")) result = firstNumber + secondNumber;
        else if (operator.equals("-")) result = firstNumber - secondNumber;
        else if (operator.equals("*")) result = firstNumber * secondNumber;
        else if (operator.equals("/")) {
            if (secondNumber == 0) {
                scrntxt.setText("Error");
                return;
            }
            result = firstNumber / secondNumber;
        }

        scrntxt.setText(String.valueOf(result));
        currentInput = String.valueOf(result);
        operator = "";
    }

    private void applyFunction(String func) {
        if (currentInput.isEmpty()) return;

        double num = Double.parseDouble(currentInput);
        double result = 0;

        switch (func) {
            case "sin": result = Math.sin(num); break;
            case "cos": result = Math.cos(num); break;
            case "tan": result = Math.tan(num); break;
            case "sinh": result = Math.sinh(num); break;
            case "cosh": result = Math.cosh(num); break;
            case "tanh": result = Math.tanh(num); break;
            case "log": result = Math.log10(num); break;
            case "square": result = num * num; break;
        }

        scrntxt.setText(String.valueOf(result));
        currentInput = String.valueOf(result);



    }
}