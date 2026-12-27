Transfer Time estimates how long a file transfer takes. Pass the file size in MB and the speed in Mbps.

```sh
docker pull ghcr.io/milvalen/transfer-time:v1.1.0
docker run --rm ghcr.io/milvalen/transfer-time:v1.1.0 500 100
```

Expected output: `Transfer time: 40 s`

Push a Git tag starting with `v` to publish an image with the same tag.
