package rabbitlabs.com.br.calculadoradeplantoes

import android.app.Application
import org.koin.android.ext.koin.androidContext
import rabbitlabs.com.br.calculadoradeplantoes.di.initKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@MainApplication)
        }
    }
}
