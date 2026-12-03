package com.example.a126lttd02_act88_2415053122234

fun String.chuanHoaTen_2234(): String{
    return this.trim()
}

fun String.vietTacTen_2234(): String{
    val daTrim = this.trim()
    if(daTrim.isEmpty())return ""
    return daTrim.split(Regex("\\s+"))
        .mapNotNull { it.firstOrNull()?.uppercase()}
        .joinToString("")
}

object QuyTacVatTu_2234{
    fun taoMaVatTu_2234(soThuTu: Int): String{
        return "VT$soThuTu"
    }

    fun phanLoai_2234(soLuong: Int): String{
        return when (soLuong){
            in 1..3 -> "Tồn ít"
            in 1..3 -> "Tồn vừa"
            in 1..3 -> "Tồn nhiều"
            else -> "Không hợp lệ"
        }
    }
}