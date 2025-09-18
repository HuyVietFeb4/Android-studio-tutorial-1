package com.example.app1

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.view.View
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.SeekBar
import android.widget.SeekBar.OnSeekBarChangeListener
import android.widget.Toast
import android.widget.ToggleButton
import android.widget.ZoomButton

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.w3c.dom.Text
import kotlin.random.Random
import kotlin.random.nextInt

class MainActivity : AppCompatActivity() {
    private lateinit var myButton: Button
    private lateinit var myTextView: TextView
    private lateinit var editText: EditText

    private lateinit var enterInches: EditText
    private lateinit var convertButton: Button
    private lateinit var textViewCms: TextView
    private val inchValue = 2.54

    private lateinit var change_color_view: View
    private lateinit var change_color_button: FloatingActionButton
    private val colors = arrayOf(Color.RED, Color.BLACK, Color.BLUE, Color.CYAN, Color.DKGRAY, Color.GREEN, Color.YELLOW)

    private lateinit var radioGroup: RadioGroup
    private lateinit var radioButton: RadioButton

    private lateinit var seek_bar: SeekBar
    private lateinit var text_view_progess: TextView

    private lateinit var toggle_button: ToggleButton
    private lateinit var text_view_toggle: TextView

    private lateinit var check_box_c: CheckBox
    private lateinit var check_box_java: CheckBox
    private lateinit var check_box_python: CheckBox
    private lateinit var text_view_choice: TextView
    private lateinit var show_button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.check_box)
//        myButton = findViewById(R.id.myButton)
//        myTextView = findViewById(R.id.myTextView)
//        editText = findViewById(R.id.editText)
//
//        myButton.text = getString(R.string.button_text)
//        myButton.setOnClickListener {
//            myTextView.visibility = View.VISIBLE
//            if (!editText.text.toString().isEmpty()) {
//                myTextView.text = "Hello ${editText.text}"
//            }
//            else {
//                myTextView.text = "WRITE SOMETHING MOTHERFUCKER"
//            }
//        }

        // inches to cms
//        enterInches = findViewById(R.id.editTextInches)
//        convertButton = findViewById(R.id.button_convert)
//        textViewCms = findViewById(R.id.textViewConvert)
//
//        convertButton.setOnClickListener {
//            val input = enterInches.text.toString()
//            val inches = input.toDoubleOrNull()
//
//            if (inches != null) {
//                textViewCms.text = (inches * inchValue).toString()
//            } else {
//                textViewCms.text = "Enter a valid number!"
//            }
//        }

//        Changes color when click on the button
//        change_color_view = findViewById(R.id.change_color_view)
//        change_color_button = findViewById(R.id.change_color_button)
//
//        change_color_button.setOnClickListener {
//            change_color_view.setBackgroundColor(colors[(0..colors.size - 1).random()]);
//        }

//        Radio button and toast
//        radioGroup = findViewById(R.id.radioGroup)
//        radioGroup.setOnCheckedChangeListener { radioGroup, id ->
//            radioButton = findViewById(id)
//            when(radioButton.id) {
//                R.id.yes_button -> {
//                    Toast.makeText(this@MainActivity, "Yes button clicked", Toast.LENGTH_LONG).show()
//                }
//                R.id.no_button -> {
//                    Toast.makeText(this@MainActivity, "No button clicked", Toast.LENGTH_LONG).show()
//                }
//                R.id.maybe_button -> {
//                    Toast.makeText(this@MainActivity, "Maybe button clicked", Toast.LENGTH_LONG).show()
//                }
//            }
//        }

//        seek bar
//        seek_bar = findViewById(R.id.seek_bar_progress)
//        text_view_progess = findViewById(R.id.text_view_progress)
//
//        seek_bar.setOnSeekBarChangeListener(object: OnSeekBarChangeListener {
//            override fun onProgressChanged(
//                seekBar: SeekBar?,
//                progress: Int,
//                fromUser: Boolean
//            ) {
//                Toast.makeText(this@MainActivity, "onProgressChanged", Toast.LENGTH_SHORT).show()
//                text_view_progess.text = "Rate " + seekBar?.progress.toString()
//            }
//
//            override fun onStartTrackingTouch(seekBar: SeekBar?) {
//                Toast.makeText(this@MainActivity, "onStartTrackingTouch", Toast.LENGTH_SHORT).show()
//            }
//
//            override fun onStopTrackingTouch(seekBar: SeekBar?) {
//                Toast.makeText(this@MainActivity, "onStopTrackingTouch", Toast.LENGTH_SHORT).show()
//                text_view_progess.text = "Rate " + seekBar?.progress.toString()
//            }
//
//        })

//        Toggle button
//        toggle_button = findViewById(R.id.toggleButton)
//        text_view_toggle = findViewById(R.id.text_view_toggle)
//        toggle_button.setOnCheckedChangeListener { compoundButton, isChecked ->
//            if(isChecked) {
//                text_view_toggle.text = "Bấm con cặc bấm lại coi đụ má mày"
//            }
//            else {
//                text_view_toggle.text = "Hello"
//            }
//        }
//
//
//        Check box
        check_box_c = findViewById(R.id.checkBoxC)
        check_box_java = findViewById(R.id.checkBoxJava)
        check_box_python = findViewById(R.id.checkBoxPython)
        text_view_choice = findViewById(R.id.textViewChoice)
        show_button = findViewById(R.id.showButton)

        show_button.setOnClickListener {
            val sb = StringBuilder()
            sb.append( check_box_c.text.toString() + " status is: " + check_box_c.isChecked + "\n" )
            sb.append( check_box_java.text.toString() + " status is: " + check_box_java.isChecked + "\n" )
            sb.append( check_box_python.text.toString() + " status is: " + check_box_python.isChecked + "\n" )

            text_view_choice.text = sb.toString()
        }
    }



}