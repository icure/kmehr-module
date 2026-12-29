# iCure KMEHR Module

![backend](https://img.shields.io/badge/backend-1f6feb)
![belgium](https://img.shields.io/badge/belgium-d97706)
![kraken](https://img.shields.io/badge/kraken-7c3aed)
![cardinal](https://img.shields.io/badge/cardinal-7c3aed)
![kmehr](https://img.shields.io/badge/kmehr-7c3aed)
![sam](https://img.shields.io/badge/sam-7c3aed)
![kotlin](https://img.shields.io/badge/kotlin-555555)
[![version](https://img.shields.io/github/v/tag/icure/kmehr-module?label=version)](https://github.com/icure/kmehr-module/tags)
[![license](https://img.shields.io/github/license/icure/kmehr-module)](LICENSE)

The Belgian eHealth features of the Kraken, the backend of the [Cardinal SDK](https://github.com/icure/cardinal-sdk).

## What it does

- **KMEHR documents**: export and import SUMEHR, SMF and medication schemes. Export other documents, such as diary notes and incapacity certificates. KMEHR is the Belgian standard for exchanging medical data.
- **Laboratory results and reports**: import and export them in formats such as Medidoc and HealthOne.
- **eFact**: create electronic invoice messages for the Belgian insurers.
- **SAM**: search the official Belgian medicines database.

## Modules

| Module | What it contains | REST API |
|---|---|---|
| `kmehr` | KMEHR documents, results and eFact | `/rest/v2/be_kmehr`, `/rest/v2/be_result_import`, `/rest/v2/be_result_export`, `/rest/v2/be_efact` |
| `sam` | The SAM medicines database | `/rest/v2/be_samv2` |
| `standalone` | An application that runs `kmehr` and `sam` without Kraken Lite | |

## How to use it

### With Kraken Lite

This is the easiest way, and you don't need to clone this repository. Follow [How to enable SAM and Kmehr modules](https://github.com/icure/kraken-lite#how-to-enable-sam-and-kmehr-modules).

### Standalone

The standalone application connects to a cloud Kraken. Choose what to start with the Spring profiles `kmehr` and `sam`, and set these properties:

| Property | Description | Needed for |
|---|---|---|
| `icure.backend.url` | The address of the Kraken | Both |
| `icure.bridge.kmehrLogin` | The login for the Kraken | Both |
| `icure.bridge.kmehrPwd` | The password for the Kraken | Both |
| `icure.couchdb.url` | The address of the CouchDB server with the SAM data | `sam` |
| `icure.couchdb.username` | The CouchDB user | `sam` |
| `icure.couchdb.password` | The CouchDB password | `sam` |

Do not commit these values.

## Development

You need Java 21 and a GitHub account with an SSH key.

```bash
git clone --recurse-submodules git@github.com:icure/kmehr-module.git
cd kmehr-module
./gradlew -x test :standalone:build
```

The shared code comes from the [kraken-common](https://github.com/icure/kraken-common) submodule. If its folder is empty, run `git submodule update --init`.

The `standalone` tests need Docker and access to iCure's private Docker images.

## Help

- [Cardinal documentation](https://docs.icure.com/)
- [Discord community](https://discord.gg/eJzV864ahA)
- Bugs: [open an issue](https://github.com/icure/kmehr-module/issues)
- Other questions: [contact@icure.com](mailto:contact@icure.com)

## License

[AGPL-3.0](LICENSE)
