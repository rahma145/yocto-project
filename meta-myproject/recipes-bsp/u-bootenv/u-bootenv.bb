SUMMARY = "U-Boot environment image"
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

DEPENDS = "u-boot-mkimage-native virtual/bootloader"

inherit deploy

S = "${WORKDIR}"

do_compile() {
    # Copier l'env par défaut de U-Boot
    cp ${DEPLOY_DIR_IMAGE}/u-boot-initial-env ${WORKDIR}/uboot-env-full.txt

    # Ajouter les variables RAUC
    echo "BOOT_ORDER=A B" >> ${WORKDIR}/uboot-env-full.txt
    echo "BOOT_A_LEFT=3" >> ${WORKDIR}/uboot-env-full.txt
    echo "BOOT_B_LEFT=3" >> ${WORKDIR}/uboot-env-full.txt

    # Générer le binaire
    mkenvimage -s 0x20000 -o ${WORKDIR}/uboot.env ${WORKDIR}/uboot-env-full.txt
}

do_deploy() {
    install -d ${DEPLOYDIR}
    install -m 0644 ${WORKDIR}/uboot.env ${DEPLOYDIR}/
}

addtask deploy after do_compile before do_build