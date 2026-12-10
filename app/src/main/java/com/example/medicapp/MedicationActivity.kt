package com.example.medicapp

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.model.MedicationFrequency
import com.example.medicapp.domain.model.MedicationStatus
import com.example.medicapp.util.util
import com.example.medicapp.viewmodel.MedicationViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.Calendar

class MedicationActivity : AppCompatActivity() {

    private lateinit var txtId: EditText
    private lateinit var txtName: EditText
    private lateinit var txtDosage: EditText
    private lateinit var txtPresentation: EditText
    private lateinit var txtFrequency: EditText
    private lateinit var txtSchedules: EditText
    private lateinit var txtQuantity: EditText
    private lateinit var tvEndDate: TextView
    private lateinit var btnSave: Button
    private lateinit var tvTitle: TextView

    private var endDay: Int = 0
    private var endMonth: Int = 0
    private var endYear: Int = 0
    private var isEditMode: Boolean = false

    private val medicationViewModel: MedicationViewModel by viewModels {
        MedicationViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_medication)

        txtId = findViewById(R.id.txtId_Medication)
        txtName = findViewById(R.id.txtName_Medication)
        txtDosage = findViewById(R.id.txtDosage_Medication)
        txtPresentation = findViewById(R.id.txtPresentation_Medication)
        txtFrequency = findViewById(R.id.txtFrequency_Medication)
        txtSchedules = findViewById(R.id.txtSchedules_Medication)
        txtQuantity = findViewById(R.id.txtQuantity_Medication)
        tvEndDate = findViewById(R.id.tvEndDate_Medication)
        btnSave = findViewById(R.id.btnSave_Medication)
        tvTitle = findViewById(R.id.tvTitle_Medication)

        val btnBack = findViewById<ImageButton>(R.id.btnBack_Medication)
        val btnSearch = findViewById<ImageButton>(R.id.btnSearch_Medication)
        val btnEndDate = findViewById<ImageButton>(R.id.btnEndDate_Medication)
        val btnHome = findViewById<Button>(R.id.btnHome_Medication)

        btnBack.setOnClickListener {
            finish()
        }

        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        resetDate()

        val medicationId = intent.getStringExtra("medication_id")
        if (!medicationId.isNullOrBlank()) {
            txtId.setText(medicationId)
            searchMedication(medicationId)
        }

        btnSearch.setOnClickListener {
            val searchId = txtId.text.toString().trim()
            if (searchId.isNotEmpty()) {
                searchMedication(searchId)
            } else {
                Toast.makeText(this, R.string.msg_required_field, Toast.LENGTH_SHORT).show()
            }
        }

        btnEndDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val day = if (endDay > 0) endDay else calendar.get(Calendar.DAY_OF_MONTH)
            val month = if (endMonth > 0) endMonth - 1 else calendar.get(Calendar.MONTH)
            val year = if (endYear > 0) endYear else calendar.get(Calendar.YEAR)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    endDay = selectedDay
                    endMonth = selectedMonth + 1
                    endYear = selectedYear
                    tvEndDate.text = getDateFormatString(endDay, endMonth, endYear)
                },
                year,
                month,
                day
            )
            datePicker.show()
        }

        btnSave.setOnClickListener {
            if (!isValidationData()) {
                return@setOnClickListener
            }

            if (isEditMode) {
                util.showDialogCondition(
                    this,
                    getString(R.string.TextSaveQuestion)
                ) { saveMedication() }
            } else {
                saveMedication()
            }
        }

        val btnPharmacy = findViewById<Button>(R.id.btnPharmacy_Medication)
        btnPharmacy.setOnClickListener {
            val intent = Intent(this, NearbyPharmaciesActivity::class.java)
            startActivity(intent)
        }

        val btnMedicationList = findViewById<Button>(R.id.btnMedicationList_Medication)
        btnMedicationList.setOnClickListener {
            val intent = Intent(this, MedicationListActivity::class.java)
            startActivity(intent)
        }

        val btnHistory = findViewById<Button>(R.id.btnHistory_Medication)
        btnHistory.setOnClickListener {
            val intent = Intent(this, IntakeHistoryActivity::class.java)
            startActivity(intent)
        }
    }

    private fun searchMedication(id: String) {
        if (id.isBlank()) return
        val progressDialog = util.showProgressDialog(this, getString(R.string.TextLoading))
        lifecycleScope.launch {
            try {
                val medication = medicationViewModel.getMedicationById(id)
                if (medication != null) {
                    isEditMode = true
                    txtId.isEnabled = false
                    txtName.setText(medication.name)
                    txtDosage.setText(medication.dosage)
                    txtPresentation.setText(medication.presentation)
                    txtFrequency.setText(medication.frequency.name)
                    txtSchedules.setText(medication.schedules.joinToString(", "))
                    txtQuantity.setText(medication.quantity.toString())

                    endDay = medication.endDate.dayOfMonth
                    endMonth = medication.endDate.monthValue
                    endYear = medication.endDate.year
                    tvEndDate.text = getDateFormatString(endDay, endMonth, endYear)

                    btnSave.text = getString(R.string.btnUpdate_Medication)
                } else {
                    Toast.makeText(
                        this@MedicationActivity,
                        getString(R.string.TextDataNoFound),
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                cleanScreen()
                Toast.makeText(
                    this@MedicationActivity,
                    e.message ?: getString(R.string.msg_not_found),
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                progressDialog.dismiss()
            }
        }
    }

    private fun resetDate() {
        val calendar = Calendar.getInstance()
        endYear = calendar.get(Calendar.YEAR)
        endMonth = calendar.get(Calendar.MONTH) + 1
        endDay = calendar.get(Calendar.DAY_OF_MONTH)
    }

    private fun getDateFormatString(day: Int, month: Int, year: Int): String {
        return "${if (day < 10) "0" else ""}$day/${if (month < 10) "0" else ""}$month/$year"
    }

    private fun cleanScreen() {
        resetDate()
        isEditMode = false
        txtId.isEnabled = true
        txtId.setText("")
        txtName.setText("")
        txtDosage.setText("")
        txtPresentation.setText("")
        txtFrequency.setText("")
        txtSchedules.setText("")
        txtQuantity.setText("")
        tvEndDate.text = ""
        btnSave.text = getString(R.string.btnSave_Medication)
    }

    private fun isValidationData(): Boolean {
        val name = txtName.text.toString().trim()
        val dosage = txtDosage.text.toString().trim()
        val presentation = txtPresentation.text.toString().trim()
        val frequencyText = txtFrequency.text.toString().trim()
        val schedulesText = txtSchedules.text.toString().trim()
        val quantityText = txtQuantity.text.toString().trim()

        if (name.isEmpty()) {
            Toast.makeText(this, R.string.msg_invalid_name, Toast.LENGTH_SHORT).show()
            return false
        }

        if (dosage.isEmpty()) {
            Toast.makeText(this, R.string.msg_invalid_dosage, Toast.LENGTH_SHORT).show()
            return false
        }

        if (presentation.isEmpty() || frequencyText.isEmpty() || schedulesText.isEmpty() || quantityText.isEmpty()) {
            Toast.makeText(this, R.string.msg_required_field, Toast.LENGTH_SHORT).show()
            return false
        }

        val quantity = quantityText.toIntOrNull()
        if (quantity == null || quantity < 0) {
            Toast.makeText(this, R.string.msg_invalid_quantity, Toast.LENGTH_SHORT).show()
            return false
        }

        if (endYear == 0) {
            Toast.makeText(this, R.string.medication_select_date, Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun saveMedication() {
        val progressDialog = util.showProgressDialog(this, getString(R.string.TextSaving))
        lifecycleScope.launch {
            try {
                val enteredId = txtId.text.toString().trim()
                val id = if (enteredId.isNotEmpty()) enteredId else System.currentTimeMillis().toString()

                val existingMedication = medicationViewModel.getMedicationById(id)
                if (existingMedication != null && !isEditMode) {
                    progressDialog.dismiss()
                    Toast.makeText(
                        this@MedicationActivity,
                        getString(R.string.TextDuplicateData),
                        Toast.LENGTH_LONG
                    ).show()
                    return@launch
                }

                val frequencyText = txtFrequency.text.toString().trim()
                val frequency = when (frequencyText) {
                    "8", getString(R.string.frequency_8_hours), "EVERY_8_HOURS" ->
                        MedicationFrequency.EVERY_8_HOURS
                    "12", getString(R.string.frequency_12_hours), "EVERY_12_HOURS" ->
                        MedicationFrequency.EVERY_12_HOURS
                    "24", getString(R.string.frequency_24_hours), "EVERY_24_HOURS" ->
                        MedicationFrequency.EVERY_24_HOURS
                    else -> MedicationFrequency.CUSTOM
                }

                val medication = Medication(
                    id = id,
                    name = txtName.text.toString().trim(),
                    dosage = txtDosage.text.toString().trim(),
                    presentation = txtPresentation.text.toString().trim(),
                    frequency = frequency,
                    schedules = txtSchedules.text.toString().split(",").map { it.trim() },
                    quantity = txtQuantity.text.toString().trim().toInt(),
                    endDate = LocalDate.of(endYear, endMonth, endDay),
                    imageUri = null,
                    status = MedicationStatus.ACTIVE,
                    notes = ""
                )

                val onCompleteCallback = {
                    progressDialog.dismiss()
                    Toast.makeText(
                        this@MedicationActivity,
                        if (isEditMode) getString(R.string.msg_update_success) else getString(R.string.TextSaveSuccess),
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                }

                if (!isEditMode) {
                    medicationViewModel.saveMedication(medication, onCompleteCallback)
                } else {
                    medicationViewModel.updateMedication(medication, onCompleteCallback)
                }
            } catch (e: Exception) {
                progressDialog.dismiss()
                Toast.makeText(
                    this@MedicationActivity,
                    e.message ?: getString(R.string.msg_save_error),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
