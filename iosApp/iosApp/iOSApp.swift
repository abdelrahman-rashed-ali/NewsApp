import SwiftUI

@main
struct iOSApp: App {
      init() {
           InitKoinKt.initKoin(koinDeclaration: nil)
       }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}