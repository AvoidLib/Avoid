package pl.olafcio.avoid_loader.shadow;

import org.jetbrains.annotations.ApiStatus;

import java.net.URL;
import java.net.URLClassLoader;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;

@ApiStatus.Internal
public class ShadowAwareClassLoader extends URLClassLoader {
    public ShadowAwareClassLoader(URL[] urls, ClassLoader parent) {
        super(shadowify(urls), parent);
    }

    public ShadowAwareClassLoader(URL[] urls) {
        super(shadowify(urls));
    }

    public ShadowAwareClassLoader(URL[] urls, ClassLoader parent, URLStreamHandlerFactory factory) {
        super(shadowify(urls), parent, factory);
    }

    public ShadowAwareClassLoader(String name, URL[] urls, ClassLoader parent) {
        super(name, shadowify(urls), parent);
    }

    public ShadowAwareClassLoader(String name, URL[] urls, ClassLoader parent, URLStreamHandlerFactory factory) {
        super(name, shadowify(urls), parent, factory);
    }

    @Override
    protected void addURL(URL url) {
        super.addURL(Shadow.shadowify(url));
    }

    private static final ArrayList<URL> PASSED_URLS
                   = new ArrayList<>();

    /// Changes bytecode of all the array's URLs to be compliant with {@link ShadowArtifacts}.
    private static URL[] shadowify(URL[] urls) {
        final URL[] out = new URL[urls.length];
        int i = 0;

        for (var url : urls) {
            if (PASSED_URLS.contains(url)) {
                out[i++] = url;
                continue;
            }

            var url1 = Shadow.shadowify(url);

            out[i++] = url1;
            PASSED_URLS.add(url1);
        }

        return out;
    }

    @Override
    protected Class<?> loadClass(String name, boolean resolve)
       throws ClassNotFoundException
    {
        name = fixName(name);

        return super.loadClass(name, resolve);
    }

    @Override
    protected Class<?> findClass(String name)
       throws ClassNotFoundException
    {
        name = fixName(name);

        return super.findClass(name);
    }

    /**
     * <b>WARNING:</b> Please note that this mechanism requires separate classfile modification for non-reflection uses!
     */
    private String fixName(String name) {
        return ShadowArtifacts.convert(name);
    }
}
