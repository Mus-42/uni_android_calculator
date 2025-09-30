package knu.mus.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

enum class OpKind {
    None,
    Add,
    Sub,
    Mul,
    Div,
}

class MainActivity : AppCompatActivity() {
    private var result: Int? = null;
    private var operation: OpKind = OpKind.None;
    private var input: StringBuffer = StringBuffer();

    private var displaySb: StringBuffer = StringBuffer();
    private lateinit var display: TextView;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display);

        // functional buttons
        findViewById<Button>(R.id.button_clear).setOnClickListener { clear() };
        findViewById<Button>(R.id.button_eq).setOnClickListener {
            finishOperation();
            updateDisplay();
        };
        findViewById<Button>(R.id.button_add).setOnClickListener {
            enterOperation(OpKind.Add);
            updateDisplay();
        };
        findViewById<Button>(R.id.button_sub).setOnClickListener {
            enterOperation(OpKind.Sub);
            updateDisplay();
        };
        findViewById<Button>(R.id.button_mul).setOnClickListener {
            enterOperation(OpKind.Mul);
            updateDisplay();
        };
        findViewById<Button>(R.id.button_div).setOnClickListener {
            enterOperation(OpKind.Div);
            updateDisplay();
        };

        // inputs
        val ids = arrayOf(
            R.id.button_0,
            R.id.button_1,
            R.id.button_2,
            R.id.button_3,
            R.id.button_4,
            R.id.button_5,
            R.id.button_6,
            R.id.button_7,
            R.id.button_8,
            R.id.button_9,
        );

        for (i in 0..<10) {
            findViewById<Button>(ids[i]).setOnClickListener {
                enterNumber(i);
                updateDisplay();
            };
        }
    }

    fun enterOperation(op: OpKind) {
        finishOperation();
        input.setLength(0);
        operation = op;
    }

    fun enterNumber(i: Int) {
        if (result != null && operation == OpKind.None) {
            result = null;
            input.setLength(0);
        }
        input.append(i.toString());
    }

    fun clear() {
        result = null;
        operation = OpKind.None;
        input.setLength(0);
        updateDisplay();
    }

    fun finishOperation() : Boolean {
        val numStr = input.toString();
        if (numStr.isEmpty())
            return false;


        val num = numStr.toIntOrNull() ?: 0;
        if (result == null) {
            result = num;
            input.setLength(0);
            operation = OpKind.None;
            return true;
        }
        val res = result ?: 0;

        result = when (operation) {
            OpKind.None -> return true
            OpKind.Add -> res + num
            OpKind.Sub -> res - num
            OpKind.Mul -> res * num
            OpKind.Div -> res / num
        };

        input.setLength(0);
        operation = OpKind.None;

        return true;
    }

    fun updateDisplay() {
        displaySb.setLength(0);
        if (result != null) {
            displaySb.append(result.toString());
        }

        val op = when (operation) {
            OpKind.None -> ""
            OpKind.Add -> " + "
            OpKind.Sub -> " - "
            OpKind.Mul -> " * "
            OpKind.Div -> " / "
        };

        displaySb.append(op);

        if (operation != OpKind.None || result == null) {
            displaySb.append(input.toString());
        }

        display.text = displaySb.toString();
    }
}