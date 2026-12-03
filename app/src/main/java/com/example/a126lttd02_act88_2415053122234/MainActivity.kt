package com.example.a126lttd02_act88_2415053122234

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val dsVatTu = mutableListOf<VatTu>()
    private lateinit var adapter: VatTuAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtTenVatTu = findViewById<EditText>(R.id.edtTenVatTu)
        val edtTonDau = findViewById<EditText>(R.id.edtTonDau)
        val btnThem = findViewById<Button>(R.id.btnThem)
        val txtDangChon = findViewById<TextView>(R.id.txtDangChon)
        val rvVatTu = findViewById<RecyclerView>(R.id.rvVatTu)

        adapter = VatTuAdapter(dsVatTu) { thongTin ->
            txtDangChon.text = "Vật tư đang chọn: $thongTin"
        }

        rvVatTu.layoutManager = LinearLayoutManager(this)
        rvVatTu.adapter = adapter

        btnThem.setOnClickListener {
            val tenRaw = edtTenVatTu.text.toString()
            val tonDauStr = edtTonDau.text.toString()

            val tenChuanHoa = tenRaw.chuanHoaTen_2234()
            if (tenChuanHoa.length !in 2..40) {
                Toast.makeText(this, "Tên vật tư phải từ 2 đến 40 ký tự", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val tonDau = tonDauStr.toIntOrNull()
            if (tonDau == null || tonDau !in 1..9) {
                Toast.makeText(this, "Tồn đầu phải từ 1 đến 9", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val maVatTu = QuyTacVatTu_2234.taoMaVatTu_2234(dsVatTu.size + 1)
            val tenVietTat = tenChuanHoa.vietTacTen_2234()
            val nhomPhanLoai = QuyTacVatTu_2234.phanLoai_2234(tonDau)

            val vatTu = VatTu(
                maVatTu_2234 = maVatTu,
                tenVatTu_2234 = tenChuanHoa,
                tonDau_2234 = tonDau,
                tenVietTat_2234 = tenVietTat,
                nhomPhanLoai_2234 = nhomPhanLoai
            )

            dsVatTu.add(vatTu)
            adapter.notifyItemInserted(dsVatTu.size - 1)

            edtTenVatTu.setText("")
            edtTonDau.setText("")
            Toast.makeText(this, "Thêm vật tư thành công", Toast.LENGTH_SHORT).show()
        }
    }
}
