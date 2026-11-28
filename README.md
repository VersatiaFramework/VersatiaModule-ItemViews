# VersatiaModule-ItemViews

The API of the ItemViews module of the [Versatia framework](https://github.com/VersatiaFramework):
items as each player sees them. A plugin registers a view for its items, and the module renders
their name and lore for every player apart, in the packets that player receives, with the context
of the window they are looking at. The items on the server never change.

```kotlin
@LocalBean
class TicketView(views: ItemViews, plugin: Plugin) : ItemView {
    private val ticket = NamespacedKey(plugin, "ticket")

    init {
        views.register(ticket, this)
    }

    override fun look(item: ItemStack, viewer: Player, context: Any?) =
        ItemLook(lore = listOf(Component.text("Valid for ${viewer.name}")))
}
```

Documentation: [ItemViews module](https://versatia.dev/experimental/modules/item-views).

Like VersatiaAPI and VersatiaCore, the module comes in two halves. This repository is the public
half, the library plugins compile against, nothing that runs:

| Package                 | What it holds                                                        |
|-------------------------|----------------------------------------------------------------------|
| `dev.versatia.itemviews` | `ItemViews`, the bean a plugin injects; `ItemView` and `ItemLook`, what a plugin's view gives |

The API names only Bukkit and Adventure types; the packets live in the implementation, the plugin
installed on the server as `VersatiaModule-ItemViews`, in the private repository
VersatiaModule-ItemViewsImpl. Its JAR carries these classes, so a plugin never bundles them.

## Using it

```kotlin
dependencies {
    compileOnly(libs.versatia.api)
    compileOnly(libs.versatia.itemviews)
}
```

```yaml
depend:
  - VersatiaCore
  - VersatiaModule-ItemViews
```

`libs.versatia.itemviews` comes from the `VersatiaCatalog` (or use
`dev.versatia:VersatiaModule-ItemViews:0.0.1`). The module is experimental, so `VersatiaStarter`
does not export it. A plugin that works without the module lists it under `softdepend:` and marks
every class naming its API with `@ConditionalOnPlugin`.

## Building

Requires JDK 25. The artifact is not on a Maven repository yet:

```bash
./gradlew publishToMavenLocal
```

publishes `dev.versatia:VersatiaModule-ItemViews` to your local Maven repository.

## License

Apache License 2.0; see [LICENSE](LICENSE).
