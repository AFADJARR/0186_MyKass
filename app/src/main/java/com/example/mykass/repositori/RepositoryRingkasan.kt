package com.example.mykass.repositori

import com.example.mykass.apiservice.ServiceApiMyKass
import com.example.mykass.modeldata.Ringkasan

interface RepositoryRingkasan {
    suspend fun getRingkasan(): Ringkasan
}

class JaringanRepositoryRingkasan(private val service: ServiceApiMyKass) : RepositoryRingkasan {
    override suspend fun getRingkasan(): Ringkasan = panggilApi { service.getRingkasan() }
}