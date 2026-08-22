package net.suranika.meimeitoletolemod.services;

import net.suranika.meimeitoletolemod.services.types.client.IClientRegistryHelper;

public final class ServicesClient {
    public static final IClientRegistryHelper CLIENT_REGISTRY = Services.load(IClientRegistryHelper.class);

    private ServicesClient() {
    }
}
