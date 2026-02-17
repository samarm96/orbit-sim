package com.sm.orbit.render;

import com.sime.gui.render.CircleRenderer2D;
import com.sime.gui.render.LineRenderer2D;
import com.sime.gui.render.Renderers;
import com.sime.gui.shaders.ShaderProgram;
import com.sime.gui.shaders.Shaders;

public class DefaultRenderers implements Renderers {

    @Override
    public LineRenderer2D lineRenderer() {
        var shaders = new ShaderProgram(LineShaders.VERTEX, LineShaders.FRAGMENT);
        return new LineRenderer2D(shaders);
    }

    @Override
    public CircleRenderer2D circleRenderer2D() {
        var shaders = new ShaderProgram(Shaders.VERTEX, Shaders.FRAGMENT);
        return new CircleRenderer2D(shaders);
    }
    
}
