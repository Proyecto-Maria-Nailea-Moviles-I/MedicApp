package com.example.medicapp

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.medicapp.data.local.IntakeEntity
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar
import kotlinx.coroutines.CancellationException

class IntakeHistoryActivity : AppCompatActivity() {

    private lateinit var tvSelectedDate: TextView
    private lateinit var tvEmpty: TextView

    private var selectedDate: LocalDate? = null
    private var allIntakes: List<IntakeEntity> = emptyList()

    private val dateFormatter =
        DateTimeFormatter.ofPattern("dd/MM/yyyy")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_intake_history)

        tvSelectedDate = findViewById(
            R.id.tvSelectedDate_History
        )

        tvEmpty = findViewById(
            R.id.tvEmpty_History
        )

        val btnBack = findViewById<ImageButton>(
            R.id.btnBack_History
        )

        val btnCalendar = findViewById<ImageButton>(
            R.id.btnCalendar_History
        )

        val btnHome = findViewById<Button>(
            R.id.btnHome_History
        )

        val btnMedicationList = findViewById<Button>(
            R.id.btnMedicationList_History
        )

        val btnPharmacy = findViewById<Button>(
            R.id.btnPharmacy_History
        )

        val btnHistory = findViewById<Button>(
            R.id.btnHistory_History
        )

        btnBack.setOnClickListener {
            finish()
        }

        btnHome.setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java)
            )
            finish()
        }

        btnCalendar.setOnClickListener {
            showDatePickerDialog()
        }

        tvSelectedDate.setOnClickListener {
            showAllIntakes()
        }

        btnHistory.setOnClickListener {
            showAllIntakes()
        }

        btnPharmacy.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    NearbyPharmaciesActivity::class.java
                )
            )
        }

        btnMedicationList.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    MedicationListActivity::class.java
                )
            )
        }

        observeIntakes()
    }


    private fun observeIntakes() {

        val app = application as MedicAppApplication

        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                try {

                    app.intakeRepository.getAllIntakes()
                        .collect { intakes ->

                            allIntakes = intakes

                            displayIntakes()
                        }

                } catch (e: CancellationException) {

                    throw e

                } catch (e: Exception) {

                    Toast.makeText(
                        this@IntakeHistoryActivity,
                        e.message ?: "Error loading intake history",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }


    private fun showDatePickerDialog() {

        val calendar = Calendar.getInstance()

        val datePicker = DatePickerDialog(
            this,
            { _, year, month, day ->

                selectedDate = LocalDate.of(
                    year,
                    month + 1,
                    day
                )

                tvSelectedDate.text =
                    selectedDate?.format(dateFormatter)

                displayIntakes()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        datePicker.show()
    }

    private fun showAllIntakes() {

        selectedDate = null

        tvSelectedDate.setText(
            R.string.history_all_dates
        )

        displayIntakes()
    }

    private fun displayIntakes() {

        val intakes =
            if (selectedDate == null) {

                allIntakes

            } else {

                allIntakes.filter {
                    it.date == selectedDate
                }
            }

        if (intakes.isEmpty()) {

            tvEmpty.setText(
                R.string.history_empty
            )

            tvEmpty.gravity = Gravity.CENTER

        } else {

            val historyText = intakes.joinToString(
                separator = "\n\n"
            ) { intake ->

                val date = intake.date.format(
                    dateFormatter
                )

                "${intake.medicationName}\n" +
                        "Date: $date\n" +
                        "Time: ${intake.time}\n" +
                        "Status: ${intake.status}"
            }

            tvEmpty.text = historyText

            tvEmpty.gravity = Gravity.START
        }
    }
}
