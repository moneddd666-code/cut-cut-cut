package io.github.cutcutcut.motionedit.core.keys
import io.github.cutcutcut.motionedit.core.model.Layer
import kotlin.math.*
object Curves {
    val names=listOf("linear","ease","bounce","cyclic","elastic","steps","random","bezier")
    fun evaluate(name:String,t:Float):Float { val x=t.coerceIn(0f,1f); if(x==0f || x==1f) return x; return when(name) {
        "ease" -> x*x*(3-2*x)
        "bounce" -> { val n=7.5625f; val d=2.75f; when { x<1/d -> n*x*x; x<2/d -> n*(x-1.5f/d).pow(2)+.75f; x<2.5f/d -> n*(x-2.25f/d).pow(2)+.9375f; else -> n*(x-2.625f/d).pow(2)+.984375f } }
        "cyclic" -> x + .12f*sin(x*2*PI).toFloat()
        "elastic" -> {
            val progress = x.toDouble()
            (2.0.pow(-10.0 * progress) * sin((10.0 * progress - 0.75) * 2.0 * PI / 3.0) + 1.0).toFloat()
        }
        "steps" -> floor(x*5)/5
        "random" -> (x + .12f*sin(floor(x*12)*78.233f)).coerceIn(0f,1f)
        "bezier" -> { var lo=0f; var hi=1f; repeat(16) { val m=(lo+hi)/2; val u=1-m; val bx=3*u*u*m*.25f+3*u*m*m*.75f+m*m*m; if(bx<x) lo=m else hi=m }; val m=(lo+hi)/2; 3*(1-m)*m*m+m*m*m }
        else -> x
    } }
    fun value(l:Layer,property:String,time:Long,base:Float):Float { val k=l.keys.filter { it.property==property }.sortedBy { it.timeMs }; if(k.isEmpty()) return base; if(time<=k.first().timeMs) return k.first().value; if(time>=k.last().timeMs) return k.last().value; val i=k.indexOfFirst { it.timeMs>time }; val a=k[i-1]; val b=k[i]; val f=evaluate(b.curve,(time-a.timeMs).toFloat()/(b.timeMs-a.timeMs)); return a.value+(b.value-a.value)*f }
}
