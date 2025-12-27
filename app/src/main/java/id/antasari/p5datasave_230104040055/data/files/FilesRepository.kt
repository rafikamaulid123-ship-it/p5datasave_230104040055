package id.antasari.p5datasave_230104040055.data.files

import android.content.Context
import java.io.File

class FilesRepository(private val context: Context) {
    
    private val filesDir: File
        get() = context.filesDir
    
    fun create(fileName: String, content: String): Boolean {
        return try {
            val file = File(filesDir, fileName)
            file.writeText(content)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    fun update(fileName: String, content: String): Boolean {
        return create(fileName, content) // Same as create, overwrites
    }
    
    fun read(fileName: String): String? {
        return try {
            val file = File(filesDir, fileName)
            if (file.exists()) file.readText() else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    
    fun delete(fileName: String): Boolean {
        return try {
            val file = File(filesDir, fileName)
            file.delete()
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    fun list(): List<FileModel> {
        return try {
            filesDir.listFiles()
                ?.filter { it.isFile }
                ?.map { file ->
                    FileModel(
                        fileName = file.name,
                        content = file.readText(),
                        lastModified = file.lastModified()
                    )
                }
                ?.sortedByDescending { it.lastModified }
                ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
