package com.example.a126lttd02_act88_2415053122234

fun String.chuanHoaTen_2234(): String {
    return this.trim().replace(Regex("\\s+"), " ")
}

fun String.vietTacTen_2234(): String {
    val daTrim = this.chuanHoaTen_2234()
    if (daTrim.isEmpty()) return ""
    return daTrim.split(Regex("\\s+"))
        .mapNotNull { it.firstOrNull()?.uppercase() }
        .joinToString("")
}

object QuyTacVatTu_2234 {
    fun taoMaVatTu_2234(soThuTu: Int): String {
        return "VT$soThuTu"
    }

    fun phanLoai_2234(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Tồn ít"
            in 4..6 -> "Tồn vừa"
            in 7..9 -> "Tồn nhiều"
            else -> "Không hợp lệ"
        }
    }
}
