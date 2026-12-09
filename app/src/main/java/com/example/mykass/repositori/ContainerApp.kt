package com.example.mykass.repositori

import com.mykass.app.apiservice.ServiceApiMyKass
import com.mykass.app.penyimpanan.TokenStorage

interface ContainerApp {
    val tokenStorage: TokenStorage
    val serviceApi: ServiceApiMyKass
}
