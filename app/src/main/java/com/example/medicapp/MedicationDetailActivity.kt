package com.example.medicapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.withTransaction
import com.example.medicapp.data.local.IntakeEntity
import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.model.MedicationStatus
import com.example.medicapp.util.util
import com.example.medicapp.viewmodel.MedicationViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.UUID

class MedicationDetailActivity : AppCompatActivity() {

    private var currentMedication: Medication? = null
    private var medicationId: String? = null

    private lateinit var tvName: TextView
    private lateinit var tvDosage: TextView
    private lateinit var tvPresentation: TextView
    private lateinit var tvFrequency: TextView
    private lateinit var tvSchedules: TextView
    private lateinit var tvNextIntake: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var tvEndDate: TextView
    private lateinit var tvStatus: TextView
    private lateinit var tvNotes: TextView

    private lateinit var btnTake: Button
    private lateinit var btnComplete: Button

    private val medicationViewModel: MedicationViewModel by viewModels {
        MedicationViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_medication_detail)

        tvName = findViewById(R.id.tvName_Detail)
        tvDosage = findViewById(R.id.tvDosage_Detail)
        tvPresentation = findViewById(R.id.tvPresentation_Detail)
        tvFrequency = findViewById(R.id.tvFrequency_Detail)
        tvSchedules = findViewById(R.id.tvSchedules_Detail)
        tvNextIntake = findViewById(R.id.tvNextIntake_Detail)
        tvQuantity = findViewById(R.id.tvQuantity_Detail)
        tvEndDate = findViewById(R.id.tvEndDate_Detail)
        tvStatus = findViewById(R.id.tvStatus_Detail)
        tvNotes = findViewById(R.id.tvNotes_Detail)

        val btnBack = findViewById<ImageButton>(
            R.id.btnBack_Detail
        )

        btnTake = findViewById(
            R.id.btnTake_Detail
        )

        btnComplete = findViewById(
            R.id.btnComplete_Detail
        )

        val btnEdit = findViewById<Button>(
            R.id.btnEdit_Detail
        )

        val btnDelete = findViewById<Button>(
            R.id.btnDelete_Detail
        )

        val btnHome = findViewById<Button>(
            R.id.btnHome_Detail
        )

        val btnMedicationList = findViewById<Button>(
            R.id.btnMedicationList_Detail
        )

        val btnPharmacy = findViewById<Button>(
            R.id.btnPharmacy_Detail
        )

        val btnHistory = findViewById<Button>(
            R.id.btnHistory_Detail
        )

        medicationId = intent.getStringExtra("medication_id")

        if (medicationId.isNullOrBlank()) {
            Toast.makeText(
                this,
                R.string.msg_not_found,
                Toast.LENGTH_SHORT
            ).show()

            finish()
            return
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnTake.setOnClickListener {
            showTakeConfirmationDialog()
        }

        btnComplete.setOnClickListener {
            showCompleteConfirmationDialog()
        }

        btnEdit.setOnClickListener {

            val medication = currentMedication

            if (medication != null) {

                util.openActivity(
                    this,
                    MedicationActivity::class.java,
                    "medication_id",
                    medication.id
                )
            }
        }

        btnDelete.setOnClickListener {
            showDeleteConfirmationDialog()
        }

        btnHome.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }

        btnMedicationList.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MedicationListActivity::class.java
                )
            )

            finish()
        }

        btnPharmacy.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    NearbyPharmaciesActivity::class.java
                )
            )
        }

        btnHistory.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    IntakeHistoryActivity::class.java
                )
            )
        }
    }

    override fun onResume() {
        super.onResume()
        loadMedication()
    }

    private fun loadMedication() {

        val id = medicationId ?: return

        lifecycleScope.launch {

            try {

                val medication =
                    medicationViewModel.getMedicationById(id)

                if (medication != null) {

                    currentMedication = medication
                    populateDetails()

                } else {

                    Toast.makeText(
                        this@MedicationDetailActivity,
                        R.string.msg_not_found,
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                Toast.makeText(
                    this@MedicationDetailActivity,
                    e.message ?: "Error loading medication",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun populateDetails() {

        val medication = currentMedication ?: return

        tvName.text = medication.name
        tvDosage.text = medication.dosage
        tvPresentation.text = medication.presentation
        tvFrequency.text = medication.frequency.name

        tvSchedules.text =
            medication.schedules.joinToString(", ")

        tvNextIntake.text =
            if (medication.schedules.isNotEmpty()) {
                medication.schedules[0]
            } else {
                "-"
            }

        tvQuantity.text = medication.quantity.toString()
        tvEndDate.text = medication.endDate.toString()
        tvStatus.text = medication.status.name

        tvNotes.text =
            if (medication.notes.isNotEmpty()) {
                medication.notes
            } else {
                "-"
            }

        btnTake.isEnabled =
            medication.status == MedicationStatus.ACTIVE &&
                    medication.quantity > 0

        btnComplete.isEnabled =
            medication.status == MedicationStatus.ACTIVE
    }

    private fun showTakeConfirmationDialog() {

        val medication = currentMedication ?: return

        if (medication.status != MedicationStatus.ACTIVE ||
            medication.quantity <= 0
        ) {
            Toast.makeText(
                this,
                "Medication is not available for intake",
                Toast.LENGTH_LONG
            ).show()

            return
        }

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_take_medication,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val btnAccept = dialogView.findViewById<Button>(
            R.id.btnAccept_DialogTake
        )

        btnAccept.setOnClickListener {

            btnAccept.isEnabled = false

            lifecycleScope.launch {

                try {

                    val app =
                        application as MedicAppApplication

                    val storedMedication =
                        medicationViewModel.getMedicationById(
                            medication.id
                        ) ?: throw Exception(
                            "Medication not found"
                        )

                    if (storedMedication.status != MedicationStatus.ACTIVE ||
                        storedMedication.quantity <= 0
                    ) {
                        Toast.makeText(
                            this@MedicationDetailActivity,
                            "Medication is not available for intake",
                            Toast.LENGTH_LONG
                        ).show()

                        return@launch
                    }

                    val updatedMedication =
                        storedMedication.copy(
                            quantity = storedMedication.quantity - 1
                        )

                    val dateTime = LocalDateTime.now()

                    val intake = IntakeEntity(
                        id = UUID.randomUUID().toString(),
                        medicationId = storedMedication.id,
                        medicationName = storedMedication.name,
                        date = dateTime.toLocalDate(),
                        time = dateTime.format(
                            DateTimeFormatter.ofPattern(
                                "HH:mm:ss"
                            )
                        ),
                        status = "TAKEN"
                    )

                    app.database.withTransaction {

                        app.medicationRepository.updateMedication(
                            updatedMedication
                        )

                        app.intakeRepository.saveIntake(
                            intake
                        )
                    }

                    currentMedication = updatedMedication

                    populateDetails()

                    Toast.makeText(
                        this@MedicationDetailActivity,
                        R.string.msg_intake_recorded,
                        Toast.LENGTH_SHORT
                    ).show()

                    dialog.dismiss()

                } catch (e: CancellationException) {
                    throw e

                } catch (e: Exception) {

                    Toast.makeText(
                        this@MedicationDetailActivity,
                        e.message ?: "Error recording intake",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {
                    btnAccept.isEnabled = true
                }
            }
        }

        dialog.show()
    }

    private fun showCompleteConfirmationDialog() {

        val medication = currentMedication ?: return

        if (medication.status != MedicationStatus.ACTIVE) {
            return
        }

        AlertDialog.Builder(this)
            .setTitle(
                R.string.btn_complete_medication
            )
            .setMessage(
                R.string.confirm_complete_medication
            )
            .setPositiveButton(
                R.string.dialog_yes
            ) { _, _ ->

                lifecycleScope.launch {

                    try {

                        val storedMedication =
                            medicationViewModel.getMedicationById(
                                medication.id
                            ) ?: throw Exception(
                                "Medication not found"
                            )

                        if (storedMedication.status != MedicationStatus.ACTIVE) {
                            Toast.makeText(
                                this@MedicationDetailActivity,
                                "Medication is no longer active",
                                Toast.LENGTH_SHORT
                            ).show()

                            return@launch
                        }

                        val updatedMedication =
                            storedMedication.copy(
                                status = MedicationStatus.COMPLETED
                            )

                        val app =
                            application as MedicAppApplication

                        app.medicationRepository.updateMedication(
                            updatedMedication
                        )

                        currentMedication = updatedMedication

                        populateDetails()

                        Toast.makeText(
                            this@MedicationDetailActivity,
                            R.string.msg_medication_completed,
                            Toast.LENGTH_SHORT
                        ).show()

                    } catch (e: CancellationException) {
                        throw e

                    } catch (e: Exception) {

                        Toast.makeText(
                            this@MedicationDetailActivity,
                            e.message ?: "Error completing medication",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
            .setNegativeButton(
                R.string.dialog_no,
                null
            )
            .show()
    }

    private fun showDeleteConfirmationDialog() {

        val dialogView = layoutInflater.inflate(
            R.layout.dialog_delete_medication,
            null
        )

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val btnCancel = dialogView.findViewById<Button>(
            R.id.btnCancel_DialogDelete
        )

        val btnConfirm = dialogView.findViewById<Button>(
            R.id.btnConfirm_DialogDelete
        )

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnConfirm.setOnClickListener {

            val medication = currentMedication

            if (medication != null) {

                btnConfirm.isEnabled = false

                lifecycleScope.launch {

                    try {

                        val app =
                            application as MedicAppApplication

                        app.medicationRepository.deleteMedication(
                            medication.id
                        )

                        Toast.makeText(
                            this@MedicationDetailActivity,
                            R.string.msg_delete_success,
                            Toast.LENGTH_SHORT
                        ).show()

                        dialog.dismiss()
                        finish()

                    } catch (e: CancellationException) {
                        throw e

                    } catch (e: Exception) {

                        Toast.makeText(
                            this@MedicationDetailActivity,
                            e.message ?: "Error deleting medication",
                            Toast.LENGTH_LONG
                        ).show()

                    } finally {
                        btnConfirm.isEnabled = true
                    }
                }
            }
        }

        dialog.show()
    }
}
