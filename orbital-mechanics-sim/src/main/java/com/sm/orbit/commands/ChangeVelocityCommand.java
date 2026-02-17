package com.sm.orbit.commands;

import com.sime.commands.WorldCommand;
import com.sime.world.World;
import com.sm.orbit.components.Velocity;

public class ChangeVelocityCommand extends WorldCommand {
    
    private final Velocity velocity;

    public ChangeVelocityCommand(int id, Velocity velocity) {
        super(id);
        this.velocity = velocity;
    }

    @Override
    public void apply(World w) {
        w.getComponentRegistry().put(getId(), velocity);
    }
    
}
