package com.example.apkrenunganhidup

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

data class Ayat(val bookName: String, val chapter: Int, val verse: Int, val text: String)

fun loadJSONFromAsset(context: Context, filename: String): String? {
    return try {
        val inputStream = context.assets.open(filename)
        val size = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        String(buffer, Charsets.UTF_8)
    } catch (ex: IOException) {
        ex.printStackTrace()
        null
    }
}

fun parseBibleJSON(jsonString: String?): List<Ayat> {
    val ayatList = mutableListOf<Ayat>()

    jsonString?.let {
        val jsonObject = JSONObject(it)
        val verses = jsonObject.getJSONArray("verses")

        for (i in 0 until verses.length()) {
            val verse = verses.getJSONObject(i)
            val bookName = verse.getString("book_name")
            val chapter = verse.getInt("chapter")
            val verseNumber = verse.getInt("verse")
            val text = verse.getString("text")

            ayatList.add(Ayat(bookName, chapter, verseNumber, text))
        }
    }

    return ayatList
}
