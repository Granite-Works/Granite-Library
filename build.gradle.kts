plugins {
    java
}

allprojects {
    group = "dev.granitelib"
    version = rootProject.property("granitelibVersion") as String
}
