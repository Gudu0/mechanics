1. Create a class for the item in `src/main/java/com/gudu0/items`
   1. Extend the Item class
   2. Add a `public static final String` called 'ITEM_ID'
   3. implement the default constructor
2. Create a `public static final Item` variable in `src/main/java/com/gudu0/ModItems
   1. Set it to the register method, and pass in a new instance of your item class, and the class's `ITEM_ID`.
   2. Add an entry to `ItemGroupEvents.modifyEntriesEvent(MECHANIC_GROUP_KEY)...` in the initialize method to add it to the creative tab.
3. Add a name for the item in `src/client/com/gudu0/client/datagen/MechanicsEnglishLanguageProvider` 
   1. In the `generateTranslations(...) method`, follow the comments to add an:
      1. Item Name
      2. Item Tooltip
4. Add the item to the `MECHANICS_ITEMS` item tag in `src/client/java/com/gudu0/client/datagen/MechanicsItemTagProvider`
5. Possibly add a recipe in `src/client/java/com/gudu0/client/datagen/`
6. Run the datagen, make sure the generated files look okay. (`src/main/generated/`)
7. Possibly add a texture to `src/main/resources/assets/mechanics/textures/item` (or use a Minecraft texture in step 8)
8. link the texture to the item in `src/main/resources/assets/mechanics/models/item/`, In a new JSON file named after the Item's `ITEM_ID`
