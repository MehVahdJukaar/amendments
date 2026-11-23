plugins {
    id("com.possible-triangle.common")
}

common {
    accessWidener()
    neoformVersion = "26.1.2-1"
}

val moonlight_version: String by extra
val supplementaries_version: String by extra
val flan_version: String by extra
val polytone_version: String by extra

dependencies {
    modCompileOnly("net.mehvahdjukaar:moonlight-common:${moonlight_version}")
    modCompileOnly("net.mehvahdjukaar:polytone-common:${polytone_version}")
    accessTransformers("net.mehvahdjukaar:moonlight-common:${moonlight_version}")

    modCompileOnly("net.mehvahdjukaar:supplementaries-common:${supplementaries_version}")
    compileOnly(files("/home/matteo/IdeaProjects/FarmersDelightRefabricated-26.1/build/classes/java/main"))

    //modCompileOnly("com.jozufozu.flywheel:flywheel-forge-${flywheel_version}")
    modCompileOnly("maven.modrinth:flan:${flan_version}-neoforge")
    //modCompileOnly("curse.maven:etched-491890:5998004")
    //modCompileOnly("curse.maven:new-thin-air-878379:5068247")
    //modCompileOnly("curse.maven:quark-243121:5093415")
    //modCompileOnly("curse.maven:cave-enhancements-597562:4388535")
    //modCompileOnly("curse.maven:soul-fire-d-662413:6248772")
}
