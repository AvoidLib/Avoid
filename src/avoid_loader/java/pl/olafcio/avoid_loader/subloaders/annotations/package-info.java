/**
 * If your transformer only annotates Minecraft, or only annotates mods,
 * consider applying one of the annotations in this package:
 * <ul>
 *     <li>{@link pl.olafcio.avoid_loader.subloaders.annotations.TransformsMinecraft TransformsMinecraft} - only triggers for Minecraft classes;</li>
 *     <li>{@link pl.olafcio.avoid_loader.subloaders.annotations.TransformsMods} - only triggers for mod classes.</li>
 * </ul>
 * <p>
 * Please consider using the {@link pl.olafcio.avoid_loader.subloaders.SpecificTransformer SpecificTransformer} if you<br/>
 *        only wish to transform specific classes.
 * <br/><p>
 * <h2>Motivation</h2>
 * These annotations are a part of <a href="https://github.com/AvoidLib/Avoid/issues?q=state%3Aopen%20label%3A⚡performance">label:performance</a>,
 * and have the goal of speeding up Avoid's APIs while still being developer-friendly.
 * <br/><br/><br/>
 * <h2>Effectiveness</h2>
 * Whether these annotations actually speed up anything is a question to each platform Avoid implementation.
 * <p>
 * Measurements for the following claims will be made soon; for now, stick to the general descriptions.
 * <br/>
 * <table>
 *     <tbody>
 *         <tr>
 *             <th>Fabric</th>
 *             <td>no impact</td>
 *         </tr>
 *         <tr>
 *             <th>NeoForge</th>
 *             <td>no impact (currently)</td>
 *         </tr>
 *         <tr>
 *             <th>Forge</th>
 *             <td>big impact</td>
 *         </tr>
 *     </tbody>
 * </table>
 */
package pl.olafcio.avoid_loader.subloaders.annotations;