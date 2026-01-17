// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.util;

/** Add your docs here. */
public class RobotPos {
  public static class BotPos {
    private String name;
    private double extensionpos;
    private double shoulderpos;
    private double wristpos;
    private int posID;

    public BotPos(
        String name, double extensionpos, double shoulderpos, double wristpos, int posID) {
      this.name = name;
      this.extensionpos = extensionpos;
      this.shoulderpos = shoulderpos;
      this.wristpos = wristpos;
      this.posID = posID;
    }

    public String getName() {
      return name;
    }

    public double getExtensionPos() {
      return extensionpos;
    }

    public double getShoulderPos() {
      return shoulderpos;
    }

    public double getWristPos() {
      return wristpos;
    }

    public int getPosID() {
      return posID;
    }
  }

  public static final BotPos HOME = new BotPos("Home", 0, 0, 0, 0);
  public static final BotPos L1 = new BotPos("L1", 0, 0, 0, 0);
  public static final BotPos L2 = new BotPos("L2", 0, 0, 0, 0);
  public static final BotPos L3 = new BotPos("L3", 0, 0, 0, 0);
  public static final BotPos L4 = new BotPos("L4", 0, 0, 0, 0);
  public static final BotPos INTAKE = new BotPos("Intake", 0, 0, 0, 0);
  public static final BotPos CLIMB = new BotPos("Climb", 0, 0, 0, 0);
}
