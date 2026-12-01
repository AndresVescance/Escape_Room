package ad.cfp.Scaperoom

import android.R
import android.os.Parcelable

data class Scaperoom(
    val id: Int,
    val enunciat: String,
    val pista: String,
    val codiSecret: Int,
    val dificultat: String,
    val estat: String,
    val pista_usada: Boolean,
    val puntsObtinguts: Int,

) : Parcelable