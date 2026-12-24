package io.github.cutcutcut.motionedit.feature.editor
import io.github.cutcutcut.motionedit.core.model.*
import org.json.JSONObject
class History {
    private val undo=ArrayDeque<String>(); private val redo=ArrayDeque<String>()
    fun record(p:Project) { undo.addLast(p.json().toString()); if(undo.size>50) undo.removeFirst(); redo.clear() }
    fun undo(p:Project):Project? { val prev=undo.removeLastOrNull()?:return null; redo.addLast(p.json().toString()); return Project.read(JSONObject(prev)) }
    fun redo(p:Project):Project? { val next=redo.removeLastOrNull()?:return null; undo.addLast(p.json().toString()); return Project.read(JSONObject(next)) }
}
