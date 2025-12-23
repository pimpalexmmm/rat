android {
    // ...
    signingConfigs {
        create("release") {
            storeFile = file("C:\\Users\\YourUser\\release-key.keystore")
            storePassword = "رمز_عبور_شما"
            keyAlias = "guardian"
            keyPassword = "رمز_عبور_شما"
        }
    }
    buildTypes {
        release {
            // ...
            signingConfig = signingConfigs.getByName("release")
        }
    }
}