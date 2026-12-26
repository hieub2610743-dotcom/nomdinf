# No Mending & Infinity (Fabric 1.20.1)

Mini-mod Fabric thuần Mixin (không cần Fabric API) chặn `minecraft:mending` và `minecraft:infinity`:
- Không roll ra ở bàn phù phép, câu cá, rương loot (`enchant_randomly`, `enchant_with_levels`) và dân làng `ArcherVillagers.sellEnchanted`.
- Không xuất hiện trong giao dịch sách của thủ thư (Librarian).
- Không ép được lên đồ qua đe (`isAcceptableItem`) hoặc qua `EnchantmentHelper.set` / `ItemStack.addEnchantment` / `EnchantedBookItem.addEnchantment`.

## Cách build ra file .jar
Yêu cầu: JDK 17 và Gradle 8.x (hoặc thả thư mục `src/` vào template `fabric-example-mod` nhánh `1.20.1` để có sẵn `gradlew`).

1. Mở terminal tại thư mục gốc của project này.
2. Chạy:
   - Nếu đã cài Gradle: `gradle build`
   - Nếu dùng Fabric template (`gradlew`): `./gradlew build` (Windows: `gradlew.bat build`)
3. Lấy file jar tại `build/libs/no-mending-infinity-1.0.0.jar` (không lấy file `-sources.jar` hay `-dev.jar` nếu có).
4. Bỏ file `.jar` vào thư mục `mods/` của server (khuyến nghị cài cả trên client để hiển thị UI đe đồng bộ).

## Bước bắt buộc đi kèm
1. Xóa `Bountiful-6.0.4+1.20.1-fabric.jar` khỏi `mods/` (và xóa `config/bountiful/` nếu có).
2. Trong `config/archers/tweaks.json`, đổi `"enable_infinity_for_crossbows": true` thành `false` (vì `ArchersMod` đăng ký `PlatformEvents.onAllowEnchanting` trả về `ALLOW` cho `Enchantments.INFINITY` trên nỏ).
3. Với map cũ đã lỡ sinh dân làng hoặc sách/đồ có sẵn trước khi cài mod, mod này chặn sinh/ép mới chứ không tự sửa giao dịch cũ đã lưu trong NBT của dân làng cũ.
