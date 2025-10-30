package com.sucy.pwd4postest285.roomcitizen

import android.os.Bundle
import android.text.InputFilter
import android.text.Spanned
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sucy.pwd4postest285.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm: CitizenViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val statusOptions = listOf("Belum Kawin", "Kawin", "Cerai Hidup", "Cerai Mati")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            statusOptions
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerStatus.adapter = adapter

        val digitFilter = arrayOf<InputFilter>(DigitsOnlyFilter())
        binding.etNIK.filters = digitFilter
        binding.etRT.filters = digitFilter
        binding.etRW.filters = digitFilter


        binding.btnSave.setOnClickListener {
            saveData()
        }


        binding.btnReset.setOnClickListener {
            clearInputs()
        }
    }

    private fun saveData() {
        val name = binding.etName.text?.toString()?.trim().orEmpty()
        val nik = binding.etNIK.text?.toString()?.trim().orEmpty()
        val kab = binding.etKabupaten.text?.toString()?.trim().orEmpty()
        val kec = binding.etKecamatan.text?.toString()?.trim().orEmpty()
        val desa = binding.etDesa.text?.toString()?.trim().orEmpty()
        val rt = binding.etRT.text?.toString()?.trim().orEmpty()
        val rw = binding.etRW.text?.toString()?.trim().orEmpty()
        val gender = when (binding.rgGender.checkedRadioButtonId) {
            binding.rbMale.id -> "Laki-Laki"
            binding.rbFemale.id -> "Perempuan"
            else -> ""
        }
        val status = binding.spinnerStatus.selectedItem?.toString() ?: ""

        if (name.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || gender.isEmpty() || status.isEmpty()
        ) {
            Toast.makeText(this, "Semua Data harus Diisi", Toast.LENGTH_SHORT).show()
            return
        }

        if (nik.length > 16 || nik.any { !it.isDigit() }) {
            Toast.makeText(this, "NIK harus berupa angka maksimal 16 digit", Toast.LENGTH_SHORT).show()
            return
        }

        val citizen = Citizen(
            name = name,
            nik = nik,
            kabupaten = kab,
            kecamatan = kec,
            desa = desa,
            rt = rt,
            rw = rw,
            gender = gender,
            status = status
        )

        vm.insert(citizen)
        Toast.makeText(this, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show()
        clearInputs()
    }

    private fun clearInputs() {
        binding.etName.text?.clear()
        binding.etNIK.text?.clear()
        binding.etKabupaten.text?.clear()
        binding.etKecamatan.text?.clear()
        binding.etDesa.text?.clear()
        binding.etRT.text?.clear()
        binding.etRW.text?.clear()
        binding.rgGender.clearCheck()
        binding.spinnerStatus.setSelection(0)
    }

    class DigitsOnlyFilter : InputFilter {
        override fun filter(
            source: CharSequence?,
            start: Int,
            end: Int,
            dest: Spanned?,
            dstart: Int,
            dend: Int
        ): CharSequence? {
            source ?: return null
            for (i in start until end) {
                if (!Character.isDigit(source[i])) return ""
            }
            return null
        }
    }
}
