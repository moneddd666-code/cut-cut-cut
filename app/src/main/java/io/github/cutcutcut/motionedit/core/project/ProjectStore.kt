package io.github.cutcutcut.motionedit.core.project
import android.content.Context
import android.net.Uri
import android.util.AtomicFile
import io.github.cutcutcut.motionedit.core.model.*
import org.json.JSONObject
import java.io.File

class ProjectStore(private val context:Context) {
    private val root=File(context.filesDir,"projects").apply { mkdirs() }
    fun dir(p:Project)=File(root,p.id)
    fun list():List<Project> = root.listFiles().orEmpty().filter { it.isDirectory }.mapNotNull { d -> runCatching { Project.read(JSONObject(String(AtomicFile(File(d,"project.json")).readFully(),Charsets.UTF_8))) }.getOrNull() }.sortedByDescending { it.updatedAt }
    fun save(p:Project) { p.updatedAt=System.currentTimeMillis(); val d=dir(p).apply { mkdirs() }; val f=AtomicFile(File(d,"project.json")); val out=f.startWrite(); try { out.write(p.json().toString(2).toByteArray()); f.finishWrite(out) } catch(e:Exception) { f.failWrite(out); throw e } }
    fun delete(p:Project) { dir(p).deleteRecursively() }
    fun duplicate(p:Project):Project { val copy=Project.read(p.json().put("id",uid()).put("name",p.name+" — копия")); val target=dir(copy); try { check(dir(p).copyRecursively(target,overwrite=false)); save(copy); return copy } catch(e:Exception) { target.deleteRecursively(); throw e } }
    fun importAsset(p:Project,uri:Uri,folder:String):String { require(folder in listOf("media","fonts")); val relative="$folder/${uid()}"; val f=File(dir(p),relative); f.parentFile!!.mkdirs(); try { context.contentResolver.openInputStream(uri)!!.use { input -> f.outputStream().use { out -> val b=ByteArray(65536); var total=0L; while(true) { val n=input.read(b); if(n<0) break; total+=n; require(total<=512L*1024*1024) { "Файл больше 512 МБ" }; out.write(b,0,n) }; require(total>0) } }; return relative } catch(e:Exception) { f.delete(); throw e } }
}
