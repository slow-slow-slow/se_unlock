package seu.seunlock;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class PaletteNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        new ResourceLocation(SeUnlock.MODID, "main"),
        () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);

    private static int nextId = 0;

    public static void init() {
        CHANNEL.messageBuilder(SetColorMessage.class, nextId++, NetworkDirection.PLAY_TO_SERVER)
            .encoder(SetColorMessage::encode)
            .decoder(SetColorMessage::new)
            .consumerMainThread(SetColorMessage::handle)
            .add();
    }

    public static void sendColor(int rgb) {
        CHANNEL.sendToServer(new SetColorMessage(rgb));
    }

    public static class SetColorMessage {
        private final int rgb;

        public SetColorMessage(int rgb) {
            this.rgb = rgb;
        }

        public SetColorMessage(FriendlyByteBuf buf) {
            this.rgb = buf.m_130242_();
        }

        public void encode(FriendlyByteBuf buf) {
            buf.m_130130_(this.rgb);
        }

        public static void handle(SetColorMessage msg, Supplier<NetworkEvent.Context> ctx) {
            ctx.get().setPacketHandled(true);
            ServerPlayer player = ctx.get().getSender();
            if (player == null) return;
            ItemStack stack = player.m_21205_();
            if (stack.m_41720_() instanceof PaletteItem) {
                PaletteItem.setColor(stack, msg.rgb);
            }
        }
    }
}
