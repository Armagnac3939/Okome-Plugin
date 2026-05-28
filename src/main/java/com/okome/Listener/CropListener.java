public class CropListener implements Listener {

    private final Okome plugin;
    private final NamespacedKey placedKey;

    public CropListener(Okome plugin) {
        this.plugin = plugin;
        this.placedKey = new NamespacedKey(plugin, "player_placed");
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        Block block = event.getBlockPlaced();

        if (!isTargetCrop(block.getType())) return;

        block.getState().getPersistentDataContainer().set(
                placedKey,
                PersistentDataType.BYTE,
                (byte) 1
        );
        block.getState().update();
    }
