plugins {
    id("com.possible-triangle.fabric")
}

fabric {
    dependOn(project(":common"))
    accessWidener(project(":common"))
}

val moonlight_version: String by extra
val codecui_version: String by extra
val supplementaries_version: String by extra
val flan_version: String by extra
val modmenu_version: String by extra
val polytone_version: String by extra

dependencies {
    modImplementation("net.mehvahdjukaar:moonlight-fabric:${moonlight_version}")
    modRuntimeOnly("net.mehvahdjukaar:codecui-fabric:${codecui_version}")
    modCompileOnly("com.terraformersmc:modmenu:${modmenu_version}")

    modCompileOnly("net.mehvahdjukaar:polytone-fabric:${polytone_version}")

    modImplementation("net.mehvahdjukaar:supplementaries-fabric:${supplementaries_version}") { exclude(group = "dev.ryanhcode.sable-companion") }
    compileOnly(files("/home/matteo/IdeaProjects/FarmersDelightRefabricated-26.1/build/classes/java/main"))

    //modCompileOnly("com.jozufozu.flywheel:flywheel-forge-${flywheel_version}")
    modCompileOnly("maven.modrinth:flan:${flan_version}-fabric")
    //modCompileOnly("curse.maven:etched-491890:5998004")
    //modCompileOnly("curse.maven:new-thin-air-878379:5068247")
    //modCompileOnly("curse.maven:quark-243121:5093415")
    //modCompileOnly("curse.maven:cave-enhancements-597562:4388535")
    //modCompileOnly("curse.maven:soul-fire-d-662413:6248772")
}
