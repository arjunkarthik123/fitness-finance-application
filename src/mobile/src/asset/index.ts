/**
 * Asset Module (MIS M7): this module provides functionality for 
 * managing asset information that can be exchanged (bought or
 * sold) by the user. Asset units are whole amoounts (i.e. 1 share,
 * 2 bonds, etc.), and the price of each asset is expressed in FLX
 * with at most two decimal places.
 * 
 * This module is heavily used in the exchange tab/screen, and the
 * portfolio tab/screen. The exchange screen uses `asset` to get the
 * list of available assets and their details, while the portfolio 
 * screen uses `asset` to get the details of the assets held by the user.
 *
 * The POC uses a hard-coded catalogue and derives available supply from
 * outstanding units held in the portfolio. Screens import `asset` only.
 */
import { localAsset } from './local';
import type { AssetClient } from './types';

export const asset: AssetClient = localAsset;

export { ASSETS } from './local';
export { AssetError, type Asset, type AssetClient, type AssetId, type AssetType } from './types';
