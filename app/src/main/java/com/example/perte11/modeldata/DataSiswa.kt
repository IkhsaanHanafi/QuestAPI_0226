package com.example.perte11.modeldata

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataSiswa(
    @SerializedName("id") @SerialName("id") val id: Int = 0,
    @SerializedName("nama") @SerialName("nama") val nama: String? = "",
    @SerializedName("alamat") @SerialName("alamat") val alamat: String? = "",
    @SerializedName(value = "telpon", alternate = ["telepon"])
    @SerialName("telepon")
    val telepon: String? = ""
)

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    val telepon: String = ""
)

fun DetailSiswa.toDataSiswa(): DataSiswa = DataSiswa(
    id = id,
    nama = nama,
    alamat = alamat,
    telepon = telepon
)

fun DataSiswa.toUIStateSiswa(isEntryValid: Boolean = false): UIStateSiswa = UIStateSiswa(
    detailSiswa = this.toDetailSiswa(),
    isEntryValid = isEntryValid
)

fun DataSiswa.toDetailSiswa(): DetailSiswa = DetailSiswa(
    id = id,
    nama = nama ?: "",
    alamat = alamat ?: "",
    telepon = telepon ?: ""
)
