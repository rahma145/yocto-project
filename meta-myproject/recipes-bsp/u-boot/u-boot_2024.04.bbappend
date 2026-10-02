FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

# The original rpi_arm64_defconfig.patch from meta-rauc-raspberrypi no longer
# applies cleanly against this u-boot version (context mismatch). Replaced
# with a regenerated version carrying the same squashfs enablement.
SRC_URI:remove = "file://rpi_arm64_defconfig.patch"
SRC_URI += "file://0001-rpi_arm64_defconfig-enable-squashfs-support.patch"
