package com.yinhe233.redstoneflightcontrolset.utils;

import java.util.Random;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper.TriState;

import net.minecraft.core.Direction;

public class DirectionHelper {
    public static final Direction X = Direction.EAST;
    public static final Direction NX = Direction.WEST;
    public static final Direction Y = Direction.UP;
    public static final Direction NY = Direction.DOWN;
    public static final Direction Z = Direction.SOUTH; //Note because of this z flip in Minecraft, cross in some cases will rotate in CCW
    public static final Direction NZ = Direction.NORTH;
    private static final Random RND = new Random(); 
    private static final Direction[] ALL_DIRS = {
        Direction.UP, Direction.DOWN, 
        Direction.NORTH, Direction.SOUTH, 
        Direction.WEST, Direction.EAST
    };

    public static Direction fakeCross(Direction a1, Direction a2){
        int[] v1 = toVec(a1); 
        int[] v2 = toVec(a2);
        int[] rst = {
            v1[1]*v2[2] - v1[2]*v2[1], 
            v1[2]*v2[0] - v1[0]*v2[2],
            v1[0]*v2[1] - v1[1]*v2[0],  
        };
        return fromVec(rst);
    }
    private static int[] toVec(Direction d1){
        if(d1 == X) return new int[] {1,0,0}; 
        if(d1 == NX) return new int[] {-1,0,0}; 
        if(d1 == Y) return new int[] {0,1,0}; 
        if(d1 == NY) return new int[] {0,-1,0}; 
        if(d1 == Z) return new int[] {0,0,1}; 
        if(d1 == NZ) return new int[] {0,0,-1}; 
        return new int[3];
    }
    private static Direction fromVec(int[] vec){
        if(vec[0] == 1) return X; 
        if(vec[0] == -1) return NX; 
        if(vec[1] == 1) return Y; 
        if(vec[1] == -1) return NY; 
        if(vec[2] == 1) return Z; 
        if(vec[2] == -1) return NZ; 
        return null;
    }
    
    public static boolean onXZ(Direction d){
        return ! (d == Direction.DOWN || d == Direction.UP);
    }

    public static boolean in6Dirs(Direction d){ //Expecting all function calls to return true, but seems bugjump does make calls with non-existing values...
        return (d == Direction.UP || d == Direction.DOWN || d == Direction.NORTH || d == Direction.SOUTH || d == Direction.WEST || d == Direction.EAST);
    }

    private static TriState judgeHelper(Direction axis, Direction forT, Direction forO){
        if (axis == forT){
            return TriState.T; 
        }else if(axis == forO){
            return TriState.O;
        }else{
            return TriState.F;
        }
    }
    /** Checks if a1 is parallel with a2. Returns TriState.T if a1==a2, Tristate.O if a1==a2.opposite, TriState.F for else */
    public static TriState parallelChecker(Direction a1, Direction a2){
        if (a1 == null || a2 == null) return TriState.F;
        return switch (a1) {
            case Direction.UP -> judgeHelper(a2, Y, NY);
            case Direction.NORTH -> judgeHelper(a2, NZ, Z);
            case Direction.SOUTH -> judgeHelper(a2, Z, NZ);
            case Direction.WEST -> judgeHelper(a2, NX, X);
            case Direction.EAST -> judgeHelper(a2, X, NX);
            default -> judgeHelper(a2, NY, Y);
        };
    }

    /** Simple parallel checker returning boolean */
    public static boolean isParallel(Direction d1, Direction d2){
        return parallelChecker(d1, d2) != TriState.F; 
    }

    /** Rotates dir around axis for 90 deg. Rotation direction follows right-hand-rule. */
    public static Direction rotate(Direction dir, Direction axis){
        if(parallelChecker(dir, axis) != TriState.F) return dir; 
        return fakeCross(dir, axis); //Remember, Minecraft, flipped
    }
    
    /** Returns a random direction that is not parallel to the given direction. */
    public static Direction rndDirNotPara(Direction that){
        if(that == null) return null; 
        int which = RND.nextInt(4);
        int ct = 0;
        for(int i=0; i<6; i++){
            if(isParallel(that, ALL_DIRS[i])) continue;
            if(ct==which) return ALL_DIRS[i]; 
            ct++; 
        }
        RedstoneFlightControlSet.LOGGER.atDebug().log("Wow how did you reach this? input = "+that );
        return null; // Should never reach
    }

}
