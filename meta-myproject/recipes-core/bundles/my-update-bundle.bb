DESCRIPTION = "My custom RAUC bundle"

inherit bundle

RAUC_BUNDLE_COMPATIBLE = "${MACHINE}"
RAUC_BUNDLE_VERSION = "v1.0"
RAUC_BUNDLE_DESCRIPTION = "My first custom RAUC bundle"
RAUC_BUNDLE_FORMAT = "verity"

RAUC_BUNDLE_SLOTS = "rootfs"
RAUC_SLOT_rootfs = "core-image-minimal"
RAUC_SLOT_rootfs[fstype] = "ext4"

RAUC_KEY_FILE = "${THISDIR}/files/ca.key.pem"
RAUC_CERT_FILE = "${THISDIR}/files/ca.cert.pem"