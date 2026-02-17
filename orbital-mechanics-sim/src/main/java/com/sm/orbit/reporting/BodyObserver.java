package com.sm.orbit.reporting;

import com.sime.reporting.Observer;
import com.sime.world.World;
import com.sm.orbit.components.Position;

public class BodyObserver implements Observer {

    @Override
    public void onInit(World world) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onInit'");
    }

    @Override
    public void onStep(World world, long step) {
        var entities = world.getEntityManager().activeEntities().stream().toList();

        for(var entity : entities) {
            var pos = world.getComponentRegistry().get(entity, Position.class);
            System.out.println("Entity: " + entity + " (" + pos.x() + ", " + pos.y() + ")");
        }
    }

    @Override
    public void onFinish(World world) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onFinish'");
    }
    
}
