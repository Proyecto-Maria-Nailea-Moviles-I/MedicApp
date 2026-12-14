package com.example.medicapp

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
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

class MedicationActivity : AppCompatActivity(),
    DatePickerDialog.OnDateSetListener {

    private lateinit var txtId: EditText
    private lateinit var txtName: EditText
    private lateinit var txtDosage: EditText
    private lateinit var txtPresentation: EditText
    private lateinit var txtFrequency: EditText
    private lateinit var txtSchedules: EditText
    private lateinit var txtQuantity: EditText
    private lateinit var tvEndDate: TextView
    private lateinit var tvTitle: TextView
    private lateinit var btnSave: Button

    private var endDay = 0
    private var endMonth = 0
    private var endYear = 0

    private var isEditMode = false
    private var currentMedication: Medication? = null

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
        tvTitle = findViewById(R.id.tvTitle_Medication)
        btnSave = findViewById(R.id.btnSave_Medication)

        val btnCancel = findViewById<Button>(
            R.id.btnCancel_Medication
        )

        val btnBack = findViewById<ImageButton>(
            R.id.btnBack_Medication
        )

        val btnSearch = findViewById<ImageButton>(
            R.id.btnSearch_Medication
        )

        val btnEndDate = findViewById<ImageButton>(
            R.id.btnEndDate_Medication
        )

        val btnHome = findViewById<Button>(
            R.id.btnHome_Medication
        )

        val btnMedicationList = findViewById<Button>(
            R.id.btnMedicationList_Medication
        )

        val btnPharmacy = findViewById<Button>(
            R.id.btnPharmacy_Medication
        )

        val btnHistory = findViewById<Button>(
            R.id.btnHistory_Medication
        )

        resetDate()

        val medicationId = intent.getStringExtra("medication_id")

        if (!medicationId.isNullOrBlank()) {
            txtId.setText(medicationId)
            searchMedication(medicationId)
        }

        btnSearch.setOnClickListener {
            searchMedication(txtId.text.toString().trim())
        }

        btnEndDate.setOnClickListener {
            showDatePickerDialog()
        }

        btnSave.setOnClickListener {
            saveMedication()
        }

        btnCancel.setOnClickListener {
            cleanScreen()
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnHome.setOnClickListener {
            startActivity(
                Intent(this, MainActivity::class.java)
            )
            finish()
        }

        btnMedicationList.setOnClickListener {
            startActivity(
                Intent(this, MedicationListActivity::class.java)
            )
        }

        btnPharmacy.setOnClickListener {
            startActivity(
                Intent(this, NearbyPharmaciesActivity::class.java)
            )
        }

        btnHistory.setOnClickListener {
            startActivity(
                Intent(this, IntakeHistoryActivity::class.java)
            )
        }
    }

    override fun onDateSet(
        view: DatePicker?,
        year: Int,
        month: Int,
        dayOfMonth: Int
    ) {
        endDay = dayOfMonth
        endMonth = month + 1
        endYear = year

        tvEndDate.text = getDateFormatString(
            endDay,
            endMonth,
            endYear
        )
    }

    private fun resetDate() {
        val calendar = Calendar.getInstance()

        endDay = calendar.get(Calendar.DAY_OF_MONTH)
        endMonth = calendar.get(Calendar.MONTH) + 1
        endYear = calendar.get(Calendar.YEAR)
    }

    private fun showDatePickerDialog() {
        val datePickerDialog = DatePickerDialog(
            this,
            this,
            endYear,
            endMonth - 1,
            endDay
        )

        datePickerDialog.show()
    }

    private fun getDateFormatString(
        day: Int,
        month: Int,
        year: Int
    ): String {
        return "%02d/%02d/%04d".format(day, month, year)
    }

    private fun searchMedication(id: String) {

        if (id.isBlank()) {
            Toast.makeText(
                this,
                R.string.msg_required_field,
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val progressDialog = util.showProgressDialog(
            this,
            getString(R.string.TextLoading)
        )

        lifecycleScope.launch {
            try {
                val medication =
                    medicationViewModel.getMedicationById(id)

                if (medication != null) {

                    currentMedication = medication
                    isEditMode = true

                    txtId.setText(medication.id)
                    txtId.isEnabled = false

                    txtName.setText(medication.name)
                    txtDosage.setText(medication.dosage)
                    txtPresentation.setText(medication.presentation)

                    when (medication.frequency) {

                        MedicationFrequency.EVERY_8_HOURS ->
                            txtFrequency.setText(
                                R.string.frequency_8_hours
                            )

                        MedicationFrequency.EVERY_12_HOURS ->
                            txtFrequency.setText(
                                R.string.frequency_12_hours
                            )

                        MedicationFrequency.EVERY_24_HOURS ->
                            txtFrequency.setText(
                                R.string.frequency_24_hours
                            )

                        MedicationFrequency.CUSTOM ->
                            txtFrequency.setText(
                                R.string.frequency_custom
                            )
                    }

                    txtSchedules.setText(
                        medication.schedules.joinToString(", ")
                    )

                    txtQuantity.setText(
                        medication.quantity.toString()
                    )

                    endDay = medication.endDate.dayOfMonth
                    endMonth = medication.endDate.monthValue
                    endYear = medication.endDate.year

                    tvEndDate.text = getDateFormatString(
                        endDay,
                        endMonth,
                        endYear
                    )

                    btnSave.setText(
                        R.string.btnUpdate_Medication
                    )

                    tvTitle.setText(
                        R.string.btnUpdate_Medication
                    )

                } else {

                    Toast.makeText(
                        this@MedicationActivity,
                        R.string.msg_not_found,
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {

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

    private fun cleanScreen() {

        resetDate()

        isEditMode = false
        currentMedication = null

        txtId.isEnabled = true
        txtId.setText("")
        txtName.setText("")
        txtDosage.setText("")
        txtPresentation.setText("")
        txtFrequency.setText("")
        txtSchedules.setText("")
        txtQuantity.setText("")

        tvEndDate.text = ""

        btnSave.setText(
            R.string.btnSave_Medication
        )

        tvTitle.setText(
            R.string.new_medication_title
        )
    }

    private fun isValidationData(): Boolean {

        val name = txtName.text.toString().trim()
        val dosage = txtDosage.text.toString().trim()
        val presentation = txtPresentation.text.toString().trim()
        val frequency = txtFrequency.text.toString().trim()
        val schedules = txtSchedules.text.toString().trim()
        val quantityText = txtQuantity.text.toString().trim()

        if (name.isEmpty()) {
            Toast.makeText(
                this,
                R.string.msg_invalid_name,
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (dosage.isEmpty()) {
            Toast.makeText(
                this,
                R.string.msg_invalid_dosage,
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (presentation.isEmpty() ||
            frequency.isEmpty() ||
            schedules.isEmpty()
        ) {
            Toast.makeText(
                this,
                R.string.msg_required_field,
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        val quantity = quantityText.toIntOrNull()

        if (quantity == null || quantity < 0) {
            Toast.makeText(
                this,
                R.string.msg_invalid_quantity,
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (tvEndDate.text.toString().isBlank()) {
            Toast.makeText(
                this,
                R.string.medication_select_date,
                Toast.LENGTH_SHORT
            ).show()
            return false
        }

        return true
    }

    private fun saveMedication() {

        if (!isValidationData()) {
            return
        }

        lifecycleScope.launch {
            try {

                val enteredId = txtId.text.toString().trim()

                val id = if (isEditMode) {
                    currentMedication?.id ?: enteredId
                } else {
                    if (enteredId.isNotBlank()) {
                        enteredId
                    } else {
                        System.currentTimeMillis().toString()
                    }
                }

                val existingMedication =
                    medicationViewModel.getMedicationById(id)

                if (!isEditMode && existingMedication != null) {

                    Toast.makeText(
                        this@MedicationActivity,
                        R.string.TextDuplicateData,
                        Toast.LENGTH_LONG
                    ).show()

                    return@launch
                }

                if (isEditMode && existingMedication == null) {

                    Toast.makeText(
                        this@MedicationActivity,
                        R.string.msg_not_found,
                        Toast.LENGTH_LONG
                    ).show()

                    return@launch
                }

                val frequencyText =
                    txtFrequency.text.toString().trim()

                val frequency = when (frequencyText) {

                    "8",
                    getString(R.string.frequency_8_hours),
                    "EVERY_8_HOURS" ->
                        MedicationFrequency.EVERY_8_HOURS

                    "12",
                    getString(R.string.frequency_12_hours),
                    "EVERY_12_HOURS" ->
                        MedicationFrequency.EVERY_12_HOURS

                    "24",
                    getString(R.string.frequency_24_hours),
                    "EVERY_24_HOURS" ->
                        MedicationFrequency.EVERY_24_HOURS

                    else -> MedicationFrequency.CUSTOM
                }

                val quantity =
                    txtQuantity.text.toString().trim().toInt()

                val medication = Medication(
                    id = id,
                    name = txtName.text.toString().trim(),
                    dosage = txtDosage.text.toString().trim(),
                    presentation = txtPresentation.text.toString().trim(),
                    frequency = frequency,
                    schedules = txtSchedules.text.toString()
                        .split(",")
                        .map { it.trim() }
                        .filter { it.isNotEmpty() },
                    quantity = quantity,
                    endDate = LocalDate.of(
                        endYear,
                        endMonth,
                        endDay
                    ),
                    imageUri = existingMedication?.imageUri,
                    status = existingMedication?.status
                        ?: MedicationStatus.ACTIVE,
                    notes = existingMedication?.notes ?: ""
                )

                if (isEditMode) {

                    AlertDialog.Builder(this@MedicationActivity)
                        .setTitle(R.string.btnUpdate_Medication)
                        .setMessage(R.string.dialog_confirmation)
                        .setPositiveButton(R.string.dialog_yes) { _, _ ->
                            saveToRoom(medication, true)
                        }
                        .setNegativeButton(
                            R.string.dialog_no,
                            null
                        )
                        .show()

                } else {
                    saveToRoom(medication, false)
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@MedicationActivity,
                    e.message ?: getString(R.string.msg_save_error),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun saveToRoom(
        medication: Medication,
        isUpdating: Boolean
    ) {

        val progressDialog = util.showProgressDialog(
            this,
            getString(R.string.TextSaving)
        )

        if (isUpdating) {

            medicationViewModel.updateMedication(medication) {

                progressDialog.dismiss()

                Toast.makeText(
                    this@MedicationActivity,
                    R.string.msg_update_success,
                    Toast.LENGTH_LONG
                ).show()

                cleanScreen()
                finish()
            }

        } else {

            medicationViewModel.saveMedication(medication) {

                progressDialog.dismiss()

                Toast.makeText(
                    this@MedicationActivity,
                    R.string.msg_save_success,
                    Toast.LENGTH_LONG
                ).show()

                cleanScreen()
                finish()
            }
        }
    }
}
