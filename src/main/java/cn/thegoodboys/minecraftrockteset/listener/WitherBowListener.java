package cn.thegoodboys.minecraftrockteset.listener;

import cn.nukkit.Player;
import cn.nukkit.entity.projectile.EntityBlueWitherSkull;
import cn.nukkit.entity.projectile.EntityWitherSkull;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.EventPriority;
import cn.nukkit.event.Listener;
import cn.nukkit.event.entity.EntityShootBowEvent;
import cn.nukkit.level.Location;
import cn.nukkit.level.Sound;
import cn.nukkit.math.Vector3;
import cn.nukkit.nbt.tag.CompoundTag;
import cn.nukkit.nbt.tag.DoubleTag;
import cn.nukkit.nbt.tag.FloatTag;
import cn.nukkit.nbt.tag.ListTag;
import cn.nukkit.scheduler.NukkitRunnable;
import cn.thegoodboys.minecraftrockteset.MinecraftRockTeset;

public class WitherBowListener implements Listener {

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    private void onShootWitherBow(EntityShootBowEvent event) {
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            event.setCancelled(true);
            Location location = player.getLocation().add(0, player.getEyeHeight(), 0);
            CompoundTag nbt = new CompoundTag()
                    .putList(new ListTag<DoubleTag>("Pos")
                            .add(new DoubleTag("", location.getX()))
                            .add(new DoubleTag("", location.getY()))
                            .add(new DoubleTag("", location.getZ()))
                    )
                    .putList(new ListTag<FloatTag>("Rotation")
                            .add(new FloatTag("", (float) location.getYaw()))
                            .add(new FloatTag("", (float) location.getPitch()))
                    )
                    .putList(new ListTag<DoubleTag>("Motion")
                            .add(new DoubleTag("", 0))
                            .add(new DoubleTag("", 0))
                            .add(new DoubleTag("", 0))
                    );
            EntityBlueWitherSkull witherSkull = new EntityBlueWitherSkull(
                    player.getLevel().getChunk((int) location.getX() >> 4, (int) location.getZ() >> 4),
                    nbt,
                    player
            );
            double force = event.getForce();
            witherSkull.setMotion(player.getDirectionVector().multiply(force * 3));
            witherSkull.spawnToAll();
            player.getLevel().addSound(new Vector3(location.getX(), location.getY(), location.getZ()),Sound.MOB_WITHER_SHOOT,0.5f,0.5f);
            new NukkitRunnable() {
                @Override
                public void run() {
                    player.sendMessage("你发射了一个凋零骷髅");
                    cancel();
                }
            }.runTaskLater(MinecraftRockTeset.getInstance(),20);
        }
    }

}