package io.github.cutcutcut.motionedit.core.model

import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

fun uid() = UUID.randomUUID().toString()
data class Key(val timeMs: Long, val property: String, val value: Float, val curve: String = "linear") {
    fun json() = JSONObject().put("timeMs",timeMs).put("property",property).put("value",value.toDouble()).put("curve",curve)
    companion object { fun read(j:JSONObject) = Key(j.getLong("timeMs"),j.getString("property"),j.getDouble("value").toFloat(),j.optString("curve","linear")) }
}
data class Layer(val id:String=uid(), var type:String="shape", var name:String="Слой", var visible:Boolean=true, var locked:Boolean=false,
    var startMs:Long=0, var endMs:Long=5000, var offsetMs:Long=0, var x:Float=.5f, var y:Float=.5f, var scale:Float=1f,
    var rotation:Float=0f, var opacity:Float=1f, var asset:String="", var text:String="Текст", var shape:String="rectangle",
    var color:Int=0xffb4a7ff.toInt(), var font:String="", var fontSize:Float=80f, val keys:MutableList<Key> = mutableListOf()) {
    fun json()=JSONObject().put("id",id).put("type",type).put("name",name).put("visible",visible).put("locked",locked)
        .put("startMs",startMs).put("endMs",endMs).put("offsetMs",offsetMs).put("x",x.toDouble()).put("y",y.toDouble())
        .put("scale",scale.toDouble()).put("rotation",rotation.toDouble()).put("opacity",opacity.toDouble()).put("asset",asset)
        .put("text",text).put("shape",shape).put("color",color).put("font",font).put("fontSize",fontSize.toDouble()).put("keys",JSONArray().apply { keys.forEach { put(it.json()) } })
    companion object { fun read(j:JSONObject):Layer = Layer(j.getString("id"),j.optString("type","shape"),j.optString("name","Слой"),j.optBoolean("visible",true),j.optBoolean("locked"),j.optLong("startMs"),j.optLong("endMs",5000),j.optLong("offsetMs"),j.optDouble("x",.5).toFloat(),j.optDouble("y",.5).toFloat(),j.optDouble("scale",1.0).toFloat(),j.optDouble("rotation",0.0).toFloat(),j.optDouble("opacity",1.0).toFloat(),j.optString("asset"),j.optString("text","Текст"),j.optString("shape","rectangle"),j.optInt("color",0xffb4a7ff.toInt()),j.optString("font"),j.optDouble("fontSize",80.0).toFloat()).apply { val a=j.optJSONArray("keys")?:JSONArray(); for(i in 0 until a.length()) keys.add(Key.read(a.getJSONObject(i))) } }
}
data class Project(val id:String=uid(),var name:String="Проект",var width:Int=1080,var height:Int=1920,var fps:Int=30,var durationMs:Long=10000,var updatedAt:Long=System.currentTimeMillis(),val layers:MutableList<Layer> = mutableListOf()) {
    fun json()=JSONObject().put("schemaVersion",1).put("id",id).put("name",name).put("width",width).put("height",height).put("fps",fps).put("durationMs",durationMs).put("updatedAt",updatedAt).put("layers",JSONArray().apply { layers.forEach { put(it.json()) } })
    companion object { fun read(j:JSONObject):Project { require(j.getInt("schemaVersion")==1); return Project(j.getString("id"),j.getString("name"),j.getInt("width"),j.getInt("height"),j.getInt("fps"),j.getLong("durationMs"),j.getLong("updatedAt")).apply { require(width in 1..3840 && height in 1..3840 && durationMs in 1..3600000); val a=j.getJSONArray("layers"); for(i in 0 until a.length()) layers.add(Layer.read(a.getJSONObject(i))) } } }
}
