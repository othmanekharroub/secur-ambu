package com.example.securambu


import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri

class FicheContentProvider : ContentProvider() {

    companion object {
        const val AUTHORITY = "com.example.securambu.provider"
        val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/fiche")
    }

    override fun onCreate(): Boolean = true

    override fun query(
        uri: Uri, projection: Array<out String>?,
        selection: String?, selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor {
        val cursor = MatrixCursor(arrayOf("contenu"))
        val contenu = FicheManager.readFiche(context!!)
        if (contenu.isNotEmpty()) {
            cursor.addRow(arrayOf(contenu))
        }
        return cursor
    }

    override fun getType(uri: Uri): String = "vnd.android.cursor.item/fiche"

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val contenu = values?.getAsString("contenu") ?: return null
        FicheManager.saveFiche(context!!, contenu)
        return CONTENT_URI
    }

    override fun update(uri: Uri, values: ContentValues?,
                        selection: String?, selectionArgs: Array<out String>?) = 0

    override fun delete(uri: Uri, selection: String?,
                        selectionArgs: Array<out String>?) = 0
}