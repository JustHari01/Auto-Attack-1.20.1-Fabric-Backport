package me.johnadept;
import me.johnadept.config.AutoAttackConfig;
import java.nio.file.Files;
public class ClientCheck implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 static void check(boolean b){if(!b)throw new AssertionError();}
 public void onPreLaunch(){
  try{
   for(String name:new String[]{"fabric.AutoAttackFabricClient","fabric.AutoAttackModMenuFactory","config.ConfigScreen","config.CustomEditBox","config.CustomStringListCell","ModEventHandlers","AutoAttackClient"})
    Class.forName("me.johnadept."+name,false,getClass().getClassLoader());
   net.minecraft.SharedConstants.tryDetectVersion();
   net.minecraft.server.Bootstrap.bootStrap();
   var file=Files.createTempDirectory(java.nio.file.Path.of("."),"auto-attack-test").resolve("test.json");
   AutoAttackConfig.setConfigPath(file);
   AutoAttackConfig.load();
   var c=AutoAttackConfig.get();
   check(c.protectTamedMobs && !c.attackNonHostile && c.disableOnLowDurability);
   check(Attacker.lowDurability(200,190,c) && !Attacker.lowDurability(200,189,c));
   check(AutoAttackClient.ENTITY_ID_WHITELIST_VALIDATOR.apply("minecraft:player").isPresent());
   check(AutoAttackClient.ENTITY_ID_WHITELIST_VALIDATOR.apply("minecraft:zombie").isEmpty());
   check(AutoAttackClient.ENTITY_ID_BLACKLIST_VALIDATOR.apply("minecraft:unknown_monster").isPresent());
   check(AutoAttackClient.ENTITY_ID_BLACKLIST_VALIDATOR.apply("").isPresent());
   check(c.entityBlacklist.contains("minecraft:armor_stand"));
   check(!AutoAttackClient.autoAttackEnabled && !AutoAttackClient.rotationModeEnabled);
   c.minHitDelay=2;c.maxHitDelay=6;
   boolean left=false,right=false;
   for(int i=0;i<10000;i++){
    int delay=Attacker.rollHitDelay(c);
    check(delay>=2 && delay<=6);
    float yaw=Rotater.nextYaw(c);
    check(Math.abs(yaw)<=c.rotationAngle);
    left|=yaw==-c.rotationAngle;right|=yaw==c.rotationAngle;
   }
   check(left && right);
   c.maxHitDelay=2;
   check(Attacker.rollHitDelay(c)==2);
   c.durabilityThreshold=17;
   AutoAttackConfig.save(); AutoAttackConfig.load();
   check(AutoAttackConfig.get().durabilityThreshold==17);
   Files.writeString(file,"null");
   AutoAttackConfig.load();
   check(AutoAttackConfig.get().durabilityThreshold==17);
   System.out.println("PASS config reload, durability, delay and rotation");
   System.exit(0);
  }catch(Throwable t){t.printStackTrace();System.exit(1);}
 }
}

