package com.sm.orbit.commands;

import com.sime.commands.WorldCommand;
import com.sime.world.World;
import com.sm.orbit.components.Position;

public class ChangePositionCommand extends WorldCommand {
    
    private final Position position;

    public ChangePositionCommand(int id, Position position) {
        super(id);
        this.position = position;
    }

    @Override
    public void apply(World w) {
        w.getComponentRegistry().put(getId(), position);
    }
    
}
