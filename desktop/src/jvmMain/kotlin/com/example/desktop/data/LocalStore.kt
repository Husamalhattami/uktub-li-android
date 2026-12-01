package com.example.desktop.data

import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.File
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.io.Serializable
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.time.Instant

/**
 * Local Windows storage boundary.
 *
 * This class deliberately hides the file format from the UI and business layer so
 * a cloud repository can be added later without changing screens.
 */
class LocalStore private constructor(private val file: File) {
    private var state: StoreState = load(file)

    @Synchronized
    fun snapshot(): StoreState = state.copy(
        openingBalances = state.openingBalances.toList(),
        products = state.products.toList(),
        parties = state.parties.toList()
    )

    @Synchronized
    fun saveOpeningBalance(entry: OpeningBalance) {
        state = state.copy(
            openingBalances = state.openingBalances
                .filterNot { it.category == entry.category && it.name == entry.name }
                .plus(entry)
        )
        persist()
    }

    @Synchronized
    fun saveProduct(product: Product) {
        state = state.copy(products = state.products.filterNot { it.id == product.id }.plus(product))
        persist()
    }

    @Synchronized
    fun saveParty(party: Party) {
        state = state.copy(parties = state.parties.filterNot { it.id == party.id }.plus(party))
        persist()
    }

    @Synchronized
    fun clearAll() {
        state = StoreState()
        persist()
    }

    fun backupTo(destination: Path) {
        Files.copy(file.toPath(), destination, StandardCopyOption.REPLACE_EXISTING)
    }

    fun restoreFrom(source: Path) {
        Files.copy(source, file.toPath(), StandardCopyOption.REPLACE_EXISTING)
        state = load(file)
    }

    private fun persist() {
        file.parentFile.mkdirs()
        val temporary = File(file.parentFile, "${file.name}.tmp")
        ObjectOutputStream(BufferedOutputStream(temporary.outputStream())).use { it.writeObject(state) }
        Files.move(
            temporary.toPath(),
            file.toPath(),
            StandardCopyOption.REPLACE_EXISTING,
            StandardCopyOption.ATOMIC_MOVE
        )
    }

    companion object {
        fun open(): LocalStore {
            val home = System.getProperty("user.home")
            val path = File(home, "Documents/HesabiStore/hesabi-store.bin")
            return LocalStore(path)
        }

        private fun load(file: File): StoreState {
            if (!file.exists()) return StoreState()
            return runCatching {
                ObjectInputStream(BufferedInputStream(file.inputStream())).use { it.readObject() as StoreState }
            }.getOrElse { StoreState() }
        }
    }
}

data class StoreState(
    val openingBalances: List<OpeningBalance> = emptyList(),
    val products: List<Product> = emptyList(),
    val parties: List<Party> = emptyList(),
    val createdAt: Long = Instant.now().toEpochMilli()
) : Serializable

data class OpeningBalance(
    val category: String,
    val name: String,
    val amount: Double,
    val notes: String = "",
    val updatedAt: Long = Instant.now().toEpochMilli()
) : Serializable

data class Product(
    val id: Long,
    val name: String,
    val quantity: Double,
    val purchasePrice: Double,
    val salePrice: Double
) : Serializable

data class Party(
    val id: Long,
    val name: String,
    val type: String,
    val openingBalance: Double
) : Serializable
