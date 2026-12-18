import SwiftUI
import Shared

struct SharedScreen: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        MainViewControllerKt.MainViewController()
    }
    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

@main
struct SharedCartApp: App {
    var body: some Scene {
        WindowGroup { SharedScreen() }
    }
}
