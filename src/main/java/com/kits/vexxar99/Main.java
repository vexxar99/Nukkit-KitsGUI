package com.kits.vexxar99;

import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.form.element.ElementButton;
import cn.nukkit.plugin.PluginBase;
import cn.nukkit.event.Listener;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.event.EventHandler;
import cn.nukkit.form.window.FormWindow;
import cn.nukkit.form.window.FormWindowSimple;
import cn.nukkit.form.response.FormResponseSimple;
import cn.nukkit.Player;
import cn.nukkit.utils.TextFormat;
import cn.nukkit.item.Item;
import cn.nukkit.item.enchantment.Enchantment;
import cn.nukkit.form.element.ElementButtonImageData;

public class Main extends PluginBase implements Listener {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("telegram @vexxar99");
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return false;
        Player player = (Player) sender;

        if(command.getName().equalsIgnoreCase("kits")) {
            Kits(player);
            return true;
        }
        return false;
    }
    private void Kits(Player player) {
        FormWindowSimple kits = new FormWindowSimple("Kits", "Выбор набора");

        kits.addButton(new ElementButton("Стартовый набор",
                new ElementButtonImageData(ElementButtonImageData.IMAGE_DATA_TYPE_PATH, "textures/items/iron_ingot")
        ));
        kits.addButton(new ElementButton("VIP набор",
                new ElementButtonImageData(ElementButtonImageData.IMAGE_DATA_TYPE_PATH, "textures/items/gold_ingot")
        ));
        kits.addButton(new ElementButton("PREMIUM набор",
                new ElementButtonImageData(ElementButtonImageData.IMAGE_DATA_TYPE_PATH, "textures/items/diamond")
        ));
        kits.addButton(new ElementButton("GLADIATOR набор",
                new ElementButtonImageData(ElementButtonImageData.IMAGE_DATA_TYPE_PATH, "textures/items/netherite_ingot")
        ));

        player.showFormWindow(kits);
    }
    @EventHandler
    public void onKitsResponse(PlayerFormRespondedEvent event) {
        Player player = event.getPlayer();
        FormWindow window = event.getWindow();
        FormResponseSimple response = (FormResponseSimple) event.getResponse();

        if(window instanceof FormWindowSimple) {
            FormWindowSimple simple = (FormWindowSimple) window;
            if(event.getResponse() == null) {
                player.sendMessage(TextFormat.DARK_PURPLE + "[Kits] "+ TextFormat.DARK_RED + "Меню выбора китов закрыто!");
                return;
            }
            int buttonid = response.getClickedButtonId();

            switch(buttonid) {
                case 0:
                    Item helmet_iron = Item.get(Item.IRON_HELMET);
                    Item chestplate_iron = Item.get(Item.IRON_CHESTPLATE);
                    Item leggings_iron = Item.get(Item.IRON_LEGGINGS);
                    Item boots_iron = Item.get(Item.IRON_BOOTS);

                    helmet_iron.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(1));
                    chestplate_iron.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(1));
                    leggings_iron.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(1));
                    boots_iron.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(1));

                    Item iron_sword = Item.get(Item.IRON_SWORD);
                    iron_sword.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_DAMAGE_ALL).setLevel(1));

                    Item iron_mine = Item.get(Item.IRON_PICKAXE);
                    iron_mine.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item iron_axe = Item.get(Item.IRON_AXE);
                    iron_axe.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item iron_shovel = Item.get(Item.IRON_SHOVEL);
                    iron_shovel.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item iron_bow = Item.get(Item.BOW);
                    iron_bow.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(1));

                    player.getInventory().setHelmet(helmet_iron);
                    player.getInventory().setChestplate(chestplate_iron);
                    player.getInventory().setLeggings(leggings_iron);
                    player.getInventory().setBoots(boots_iron);

                    player.getInventory().setItem(0, iron_sword);
                    player.getInventory().setItem(1, iron_mine);
                    player.getInventory().setItem(2, iron_axe);
                    player.getInventory().setItem(3, iron_shovel);
                    player.getInventory().setItem(4, iron_bow);

                    player.getInventory().setItem(5, Item.get(Item.COOKED_CHICKEN, 0, 16));
                    player.getInventory().setItem(6, Item.get(Item.ENDER_PEARL, 0, 4));
                    player.getInventory().setItem(9, Item.get(Item.ARROW, 0, 16));

                    player.sendMessage(TextFormat.DARK_PURPLE + "[Kits] " + TextFormat.GREEN + "Стартовый набор успешно получен");
                    break;
                case 1:
                    Item helmet_diamond = Item.get(Item.DIAMOND_HELMET);
                    Item chestplate_diamond = Item.get(Item.DIAMOND_CHESTPLATE);
                    Item leggings_diamond = Item.get(Item.DIAMOND_LEGGINGS);
                    Item boots_diamond = Item.get(Item.DIAMOND_BOOTS);

                    helmet_diamond.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(2));
                    chestplate_diamond.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(2));
                    leggings_diamond.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(2));
                    boots_diamond.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(2));

                    Item diamond_sword = Item.get(Item.IRON_SWORD);
                    diamond_sword.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_DAMAGE_ALL).setLevel(1));

                    Item diamond_mine = Item.get(Item.IRON_PICKAXE);
                    diamond_mine.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item diamond_axe = Item.get(Item.IRON_AXE);
                    diamond_axe.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item diamond_shovel = Item.get(Item.IRON_SHOVEL);
                    diamond_shovel.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(1));

                    Item diamond_bow = Item.get(Item.BOW);
                    diamond_bow.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(1));

                    player.getInventory().setHelmet(helmet_diamond);
                    player.getInventory().setChestplate(chestplate_diamond);
                    player.getInventory().setLeggings(leggings_diamond);
                    player.getInventory().setBoots(boots_diamond);

                    player.getInventory().setItem(0, diamond_sword);
                    player.getInventory().setItem(1, diamond_mine);
                    player.getInventory().setItem(2, diamond_axe);
                    player.getInventory().setItem(3, diamond_shovel);
                    player.getInventory().setItem(4, diamond_bow);

                    player.getInventory().setItem(5, Item.get(Item.COOKED_CHICKEN, 0, 32));
                    player.getInventory().setItem(6, Item.get(Item.ENDER_PEARL, 0, 16));
                    player.getInventory().setItem(9, Item.get(Item.ARROW, 0, 32));

                    player.sendMessage(TextFormat.DARK_PURPLE + "[Kits] " + TextFormat.GREEN + "VIP набор успешно получен");
                    break;
                case 2:
                    Item helmet_diamond2 = Item.get(Item.DIAMOND_HELMET);
                    Item chestplate_diamond2 = Item.get(Item.DIAMOND_CHESTPLATE);
                    Item leggings_diamond2 = Item.get(Item.DIAMOND_LEGGINGS);
                    Item boots_diamond2 = Item.get(Item.DIAMOND_BOOTS);

                    helmet_diamond2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    chestplate_diamond2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    leggings_diamond2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    boots_diamond2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));

                    Item diamond_sword2 = Item.get(Item.DIAMOND_SWORD);
                    diamond_sword2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_DAMAGE_ALL).setLevel(3));

                    Item diamond_mine2 = Item.get(Item.DIAMOND_PICKAXE);
                    diamond_mine2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(3));

                    Item diamond_axe2 = Item.get(Item.DIAMOND_AXE);
                    diamond_axe2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(3));

                    Item diamond_shovel2 = Item.get(Item.DIAMOND_SHOVEL);
                    diamond_shovel2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(3));

                    Item diamond_bow2 = Item.get(Item.BOW);
                    diamond_bow2.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(3));

                    player.getInventory().setHelmet(helmet_diamond2);
                    player.getInventory().setChestplate(chestplate_diamond2);
                    player.getInventory().setLeggings(leggings_diamond2);
                    player.getInventory().setBoots(boots_diamond2);

                    player.getInventory().setItem(0, diamond_sword2);
                    player.getInventory().setItem(1, diamond_mine2);
                    player.getInventory().setItem(2, diamond_axe2);
                    player.getInventory().setItem(3, diamond_shovel2);
                    player.getInventory().setItem(4, diamond_bow2);

                    player.getInventory().setItem(5, Item.get(Item.COOKED_CHICKEN, 0, 32));
                    player.getInventory().setItem(6, Item.get(Item.ENDER_PEARL, 0, 16));
                    player.getInventory().setItem(7, Item.get(Item.GOLDEN_APPLE, 0, 3));
                    player.getInventory().setItem(12, Item.get(Item.ARROW, 0, 32));

                    player.sendMessage(TextFormat.DARK_PURPLE + "[Kits] " + TextFormat.GREEN + "PREMIUM набор успешно получен");
                    break;
                case 3:
                    Item helmet_netherite = Item.get(Item.NETHERITE_HELMET);
                    Item chestplate_netherite = Item.get(Item.NETHERITE_CHESTPLATE);
                    Item leggings_netherite = Item.get(Item.NETHERITE_LEGGINGS);
                    Item boots_netherite = Item.get(Item.NETHERITE_BOOTS);

                    helmet_netherite.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    chestplate_netherite.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    leggings_netherite.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));
                    boots_netherite.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_PROTECTION_ALL).setLevel(3));

                    Item netherite_sword = Item.get(Item.NETHERITE_SWORD);
                    netherite_sword.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_DAMAGE_ALL).setLevel(5));

                    Item netherite_mine = Item.get(Item.NETHERITE_PICKAXE);
                    netherite_mine.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(5));

                    Item netherite_axe = Item.get(Item.NETHERITE_AXE);
                    netherite_axe.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(5));

                    Item netherite_shovel = Item.get(Item.NETHERITE_SHOVEL);
                    netherite_shovel.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_EFFICIENCY).setLevel(5));

                    Item netherite_bow = Item.get(Item.BOW);
                    netherite_bow.addEnchantment(Enchantment.getEnchantment(Enchantment.ID_BOW_POWER).setLevel(5));

                    player.getInventory().setHelmet(helmet_netherite);
                    player.getInventory().setChestplate(chestplate_netherite);
                    player.getInventory().setLeggings(leggings_netherite);
                    player.getInventory().setBoots(boots_netherite);

                    player.getInventory().setItem(0, netherite_sword);
                    player.getInventory().setItem(1, netherite_mine);
                    player.getInventory().setItem(2, netherite_axe);
                    player.getInventory().setItem(3, netherite_shovel);
                    player.getInventory().setItem(4, netherite_bow);

                    player.getInventory().setItem(5, Item.get(Item.COOKED_CHICKEN, 0, 32));
                    player.getInventory().setItem(7, Item.get(Item.GOLDEN_APPLE_ENCHANTED, 0, 12));
                    player.getInventory().setItem(6, Item.get(Item.ENDER_PEARL, 0, 16));
                    player.getInventory().setItem(9, Item.get(Item.ARROW, 0, 64));


                    player.sendMessage(TextFormat.DARK_PURPLE + "[Kits] " + TextFormat.GREEN + "GLADIATOR набор успешно получен");
                    break;
                default:
                    player.sendMessage(TextFormat.DARK_RED + "нету такого набора");
                    break;
            }
        }
    }
}