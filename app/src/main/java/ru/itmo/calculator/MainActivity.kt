package ru.itmo.calculator

import android.app.Activity
import android.app.Dialog
import android.os.Bundle
import android.view.Window
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ru.itmo.calculator.databinding.ActivityMainBinding
import ru.itmo.calculator.expression.Expressions
import java.math.BigDecimal

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState().collect { dataState ->
                    binding.mathOperation.text = dataState.result
                    binding.buttonVariableX?.text = if (dataState.x > 0.0) getString(R.string.x).format(dataState.x) else getString(R.string.variable_x)
                    binding.buttonVariableY?.text = if (dataState.y > 0.0) getString(R.string.y).format(dataState.y) else getString(R.string.variable_y)
                    binding.buttonVariableZ?.text = if (dataState.z > 0.0) getString(R.string.z).format(dataState.z) else getString(R.string.variable_z)
                }
            }
        }

        with(binding) {
            listOf(
                button0,
                button1,
                button2,
                button3,
                button4,
                button5,
                button6,
                button7,
                button8,
                button9).forEach { it.setOnClickListener { onClickNumber((it as TextView).text.toString() )} }

            buttonPlus.setOnClickListener { onClickNumber("+") }
            buttonMinus.setOnClickListener { onClickNumber("-") }
            buttonMultiplication.setOnClickListener { onClickNumber("*") }
            buttonDivision.setOnClickListener { onClickNumber("/") }
            buttonEquals.setOnClickListener { onClickEquals() }
            buttonAC.setOnClickListener { viewModel.clear() }
            buttonDelimiter.setOnClickListener { onClickNumber(",") }
            buttonPercent.setOnClickListener { onClickNumber("%") }
            buttonLeftParenthesis?.setOnClickListener { onClickNumber("(") }
            buttonRightParenthesis?.setOnClickListener { onClickNumber(")") }
            buttonSQRT?.setOnClickListener { onClickNumber("√") }
            buttonLogE?.setOnClickListener { onClickNumber("ln") }
            buttonLog10?.setOnClickListener { onClickNumber("log") }
            buttonVariableX?.setOnClickListener { onClickNumber("X") }
            buttonVariableY?.setOnClickListener { onClickNumber("Y") }
            buttonVariableZ?.setOnClickListener { onClickNumber("Z") }

            buttonVariableX?.setOnLongClickListener {
                showDialog {
                    viewModel.onClickX(it)
                }
                true
            }
            buttonVariableY?.setOnLongClickListener {
                showDialog {
                    viewModel.onClickY(it)
                }
                true
            }
            buttonVariableZ?.setOnLongClickListener {
                showDialog {
                    viewModel.onClickZ(it)
                }
                true
            }

        }
    }

    private fun onClickNumber(number: String) {
        viewModel.onClickNumber(number)
    }

    private fun onClickEquals() {
        val text = binding.mathOperation.text.toString()
        viewModel.onClickEquals(text)
    }

    private fun showDialog(onClickListener: (String) -> Unit) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_layout)

        val editText = dialog.findViewById(R.id.edittext) as EditText

        val yesBtn = dialog.findViewById(R.id.ok) as Button
        yesBtn.setOnClickListener {
            val result = editText.text.toString()
            if (result.isNotEmpty()) onClickListener.invoke(result)
            dialog.dismiss()
        }

        dialog.show()
    }

}