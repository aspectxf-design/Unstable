package unstable.story;

import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Écran principal : onglets à gauche, liste au centre, fiche à droite. Tout se touche au doigt. */
public class StoryScreen extends Screen {
    private static final String[] TABS = {"Campagnes", "Épisodes", "Duels", "Carte", "Perfs", "Originales", "Aventures", "Arcs"};
    private static int tab = 0;
    private static int page = 0;
    private static Missions.Mission selected;

    public StoryScreen() {
        super(Component.literal("Unstable Story"));
    }

    private int left() { return Math.max(4, width / 2 - 210); }
    private int panelWidth() { return Math.min(420, width - 8); }
    private int listWidth() { return (panelWidth() - 90) / 2; }
    private int rows() { return Math.max(7, (height - 70) / 22); }

    @Override
    protected void init() {
        int x = left();
        for (int i = 0; i < TABS.length; i++) {
            int t = i;
            Button b = Button.builder(Component.literal(TABS[i]), btn -> {
                tab = t;
                page = 0;
                selected = null;
                rebuildWidgets();
            }).bounds(x + 4, 30 + i * 18, 76, 18).build();
            b.active = tab != i;
            addRenderableWidget(b);
        }
        button("Archives", x + 4, 30 + 8 * 18, 76, () -> command("story archives"));
        button("Arrêter", x + 4, 30 + 9 * 18, 76, () -> send(999));

        List<Missions.Mission> list = Missions.ALL.stream().filter(m -> m.tab() == tab).toList();
        int pages = Math.max(1, (list.size() + rows() - 1) / rows());
        page = Math.floorMod(page, pages);
        if (selected == null) selected = list.get(page * rows());

        int lx = x + 86;
        for (int i = 0; i < rows() && page * rows() + i < list.size(); i++) {
            Missions.Mission m = list.get(page * rows() + i);
            button(m == selected ? "» " + m.title() : m.title(), lx, 30 + i * 22, listWidth(), () -> {
                selected = m;
                rebuildWidgets();
            });
        }
        int by = 32 + rows() * 22;
        button("<", lx, by, 30, () -> { page--; selected = null; rebuildWidgets(); });
        button(">", lx + listWidth() - 30, by, 30, () -> { page++; selected = null; rebuildWidgets(); });

        int dx = lx + listWidth() + 6;
        button("Kits / Liberté", x + panelWidth() - 94, 10, 90, () -> command("story"));
        button(tab == 4 ? "Appliquer" : tab == 7 && selected.num() >= 3000 ? "Ouvrir" : "▶ Jouer", dx, by, listWidth() - 6, () -> send(selected.num()));
    }

    private void button(String label, int x, int y, int w, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(label), b -> action.run()).bounds(x, y, w, 18).build());
    }

    private void send(int value) {
        command("trigger rg_menu set " + value);
    }

    private void command(String command) {
        if (minecraft.player == null) return;
        onClose();
        minecraft.player.connection.sendCommand(command);
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.renderBackground(g, mouseX, mouseY, delta);
        int x = left();
        int bottom = 56 + rows() * 22;
        g.fillGradient(x, 8, x + panelWidth(), bottom, 0xF0142730, 0xF00A1014);
        g.fill(x + 86 + listWidth() + 2, 28, x + panelWidth() - 4, 28 + rows() * 22, 0x502FD3B5);
        g.fill(x, 8, x + panelWidth(), 11, 0xFF2FD3B5);
        g.fill(x + 83, 26, x + 84, bottom - 4, 0x802FD3B5);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        int x = left();
        g.drawString(font, "UNSTABLE STORY v0.28", x + 26, 16, 0xFFFFFFFF, true);
        var icon = switch (tab) {
            case 0 -> Items.NETHERITE_SWORD;
            case 1 -> Items.WRITABLE_BOOK;
            case 2 -> Items.MACE;
            case 3 -> Items.FILLED_MAP;
            case 4 -> Items.REDSTONE;
            case 5 -> Items.AMETHYST_SHARD;
            case 7 -> Items.BOOKSHELF;
            default -> Items.DIAMOND_PICKAXE;
        };
        g.renderItem(new ItemStack(icon), x + 6, 12);
        long count = Missions.ALL.stream().filter(m -> m.tab() == tab).count();
        int pages = Math.max(1, (int) ((count + rows() - 1) / rows()));
        String label = (page + 1) + " / " + pages;
        g.drawString(font, label, x + 86 + listWidth() / 2 - font.width(label) / 2, 38 + rows() * 22, 0xFF9FB4BA, false);
        if (selected == null) return;
        int dx = x + 86 + listWidth() + 6;
        int y = 32;
        for (var line : font.split(Component.literal(selected.title()), listWidth() - 6)) {
            g.drawString(font, line, dx, y, 0xFFFFD36A, true);
            y += 11;
        }
        y += 6;
        for (var line : font.split(Component.literal(selected.info()), listWidth() - 6)) {
            g.drawString(font, line, dx, y, 0xFFE0E6E8, false);
            y += 11;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
